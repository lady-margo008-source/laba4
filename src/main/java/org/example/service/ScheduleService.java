package org.example.service;

import org.example.model.DaySchedule;
import org.example.model.GroupSchedule;
import org.example.model.Lesson;
import org.springframework.stereotype.Service;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.WeekFields;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;

@Service
public class ScheduleService {

    private final EtuScheduleClient apiClient;

    public ScheduleService(EtuScheduleClient apiClient) {
        this.apiClient = apiClient;
    }


    public String getScheduleForDay(String groupNumber, String dayName, String weekNumber) {
        GroupSchedule schedule = apiClient.fetchSchedule(groupNumber);
        if (schedule == null || schedule.getDays() == null) {
            return "Не удалось найти расписание для группы " + groupNumber + ". Проверь номер группы.";
        }

        String dayIndex = mapDayNameToIndex(dayName);
        if (dayIndex == null) {
            return "Неизвестный день недели: " + dayName + ".\nПример: понедельник 1 2301";
        }

        if (!weekNumber.equals("1") && !weekNumber.equals("2")) {
            return "Номер недели должен быть 1 (нечётная) или 2 (чётная).";
        }

        DaySchedule day = schedule.getDays().get(dayIndex);
        if (day == null || day.getLessons() == null || day.getLessons().isEmpty()) {
            return "В этот день (" + dayName + ") занятий нет!";
        }

        List<Lesson> filteredLessons = filterLessonsByWeek(day.getLessons(), weekNumber);
        if (filteredLessons.isEmpty()) {
            return "На " + weekNumber + "-й неделе в " + day.getName().toLowerCase() + " занятий нет!";
        }

        StringBuilder sb = new StringBuilder();
        sb.append("Расписание для группы ").append(groupNumber)
                .append(" (").append(day.getName()).append(", неделя ").append(weekNumber).append("):\n\n");

        for (Lesson lesson : filteredLessons) {
            sb.append(lesson.formatInfo()).append("\n\n");
        }
        return sb.toString().trim();
    }

    public String getTomorrowSchedule(String groupNumber) {
        LocalDate tomorrow = LocalDate.now().plusDays(1);
        if (tomorrow.getDayOfWeek() == DayOfWeek.SUNDAY) {
            return "Завтра воскресенье — выходной день!";
        }

        String dayIndex = String.valueOf(tomorrow.getDayOfWeek().getValue() - 1);
        String weekNumber = getWeekParity(tomorrow);

        GroupSchedule schedule = apiClient.fetchSchedule(groupNumber);
        if (schedule == null || schedule.getDays() == null) {
            return "Не удалось найти расписание для группы " + groupNumber + ".";
        }

        DaySchedule day = schedule.getDays().get(dayIndex);
        if (day == null || day.getLessons() == null) {
            return "Завтра занятий нет!";
        }

        List<Lesson> filtered = filterLessonsByWeek(day.getLessons(), weekNumber);
        if (filtered.isEmpty()) {
            return "Завтра (" + day.getName() + ", неделя " + weekNumber + ") пар нет!";
        }

        StringBuilder sb = new StringBuilder();
        sb.append("Расписание на завтра (").append(day.getName())
                .append(", неделя ").append(weekNumber).append("):\n\n");
        for (Lesson lesson : filtered) {
            sb.append(lesson.formatInfo()).append("\n\n");
        }
        return sb.toString().trim();
    }


    public String getNearLesson(String groupNumber) {
        GroupSchedule schedule = apiClient.fetchSchedule(groupNumber);
        if (schedule == null || schedule.getDays() == null) {
            return "Не удалось найти расписание для группы " + groupNumber + ".";
        }

        LocalDate today = LocalDate.now();
        LocalTime now = LocalTime.now();
        DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("HH:mm");


        for (int offset = 0; offset < 7; offset++) {
            LocalDate checkDate = today.plusDays(offset);
            if (checkDate.getDayOfWeek() == DayOfWeek.SUNDAY) {
                continue;
            }

            String dayIndex = String.valueOf(checkDate.getDayOfWeek().getValue() - 1);
            String weekNumber = getWeekParity(checkDate);
            DaySchedule day = schedule.getDays().get(dayIndex);

            if (day != null && day.getLessons() != null) {
                List<Lesson> lessons = filterLessonsByWeek(day.getLessons(), weekNumber);
                for (Lesson lesson : lessons) {
                    if (offset > 0) {
                        return "Ближайшая пара (" + day.getName() + "):\n\n" + lesson.formatInfo();
                    }
                    LocalTime startTime = LocalTime.parse(lesson.getStartTime(), timeFormatter);
                    if (startTime.isAfter(now)) {
                        return "Ближайшая пара сегодня:\n\n" + lesson.formatInfo();
                    }
                }
            }
        }
        return "На ближайшую неделю занятий не найдено!";
    }

    // 4. Всё расписание группы на обе недели
    public String getAllSchedule(String groupNumber) {
        GroupSchedule schedule = apiClient.fetchSchedule(groupNumber);
        if (schedule == null || schedule.getDays() == null) {
            return "Не удалось найти расписание для группы " + groupNumber + ".";
        }

        StringBuilder sb = new StringBuilder("Полное расписание группы " + groupNumber + ":\n\n");
        Map<String, DaySchedule> days = schedule.getDays();

        for (int i = 0; i < 6; i++) {
            DaySchedule day = days.get(String.valueOf(i));
            if (day != null && day.getLessons() != null && !day.getLessons().isEmpty()) {
                sb.append("🔹 ").append(day.getName().toUpperCase()).append("\n");
                for (Lesson lesson : day.getLessons()) {
                    String weekLabel = lesson.getWeek().equals("all") ? "каждая нед." : lesson.getWeek() + " нед.";
                    sb.append("[").append(weekLabel).append("] ")
                            .append(lesson.getStartTime()).append("–").append(lesson.getEndTime())
                            .append(" — ").append(lesson.getName()).append(" (").append(lesson.getSubjectType()).append(")\n");
                }
                sb.append("\n");
            }
        }
        return sb.toString().trim();
    }


    private List<Lesson> filterLessonsByWeek(List<Lesson> lessons, String weekNumber) {
        List<Lesson> result = new ArrayList<>();
        for (Lesson lesson : lessons) {
            if ("all".equalsIgnoreCase(lesson.getWeek()) || weekNumber.equals(lesson.getWeek())) {
                result.add(lesson);
            }
        }
        return result;
    }

    private String getWeekParity(LocalDate date) {
        int weekOfYear = date.get(WeekFields.of(Locale.getDefault()).weekOfWeekBasedYear());
        return (weekOfYear % 2 == 0) ? "1" : "2";
    }

    private String mapDayNameToIndex(String dayName) {
        return switch (dayName.trim().toLowerCase()) {
            case "понедельник", "пн", "monday" -> "0";
            case "вторник", "вт", "tuesday" -> "1";
            case "среда", "ср", "wednesday" -> "2";
            case "четверг", "чт", "thursday" -> "3";
            case "пятница", "пт", "friday" -> "4";
            case "суббота", "сб", "saturday" -> "5";
            default -> null;
        };
    }
}