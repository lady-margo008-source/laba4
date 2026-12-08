package org.example.command;

import org.example.service.ScheduleService;
import org.springframework.stereotype.Component;

@Component
public class AllScheduleCommand implements BotCommand {

    private final ScheduleService scheduleService;

    public AllScheduleCommand(ScheduleService scheduleService) {
        this.scheduleService = scheduleService;
    }

    @Override
    public String getCommandName() {
        return "all";
    }

    @Override
    public String execute(String[] args) {
        if (args.length < 2) {
            return "⚠️ Укажи номер группы после команды!\nПример: all 2301";
        }
        return scheduleService.getAllSchedule(args[1]);
    }
}