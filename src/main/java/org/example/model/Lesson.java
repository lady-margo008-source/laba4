package org.example.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
public class Lesson {

    private String name;
    private String subjectType;
    private String teacher;
    private String room;
    private String week;

    @JsonProperty("start_time")
    private String startTime;

    @JsonProperty("end_time")
    private String endTime;

    public String getName() {
        return name;
    }

    public String getSubjectType() {
        return subjectType;
    }

    public String getTeacher() {
        return teacher;
    }

    public String getRoom() {
        return room;
    }

    public String getWeek() {
        return week;
    }

    public String getStartTime() {
        return startTime;
    }

    public String getEndTime() {
        return endTime;
    }

    // Красивое текстовое представление одной пары для вывода в Telegram
    public String formatInfo() {
        String roomInfo = (room != null && !room.isEmpty()) ? "ауд. " + room : "дистанционно / без ауд.";
        String teacherInfo = (teacher != null && !teacher.isEmpty()) ? teacher : "преподаватель не указан";
        return String.format("🕒 %s–%s | %s (%s)\n📍 %s | 👤 %s",
                startTime, endTime, name, subjectType, roomInfo, teacherInfo);
    }
}