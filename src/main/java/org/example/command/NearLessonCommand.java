package org.example.command;

import org.example.service.ScheduleService;
import org.springframework.stereotype.Component;

@Component
public class NearLessonCommand implements BotCommand {

    private final ScheduleService scheduleService;

    public NearLessonCommand(ScheduleService scheduleService) {
        this.scheduleService = scheduleService;
    }

    @Override
    public String getCommandName() {
        return "near_lesson";
    }

    @Override
    public String execute(String[] args) {
        if (args.length < 2) {
            return "⚠️ Укажи номер группы после команды!\nПример: near_lesson 2301";
        }
        return scheduleService.getNearLesson(args[1]);
    }
}