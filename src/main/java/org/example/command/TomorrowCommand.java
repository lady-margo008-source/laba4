package org.example.command;

import org.example.service.ScheduleService;
import org.springframework.stereotype.Component;

@Component
public class TomorrowCommand implements BotCommand {

    private final ScheduleService scheduleService;

    public TomorrowCommand(ScheduleService scheduleService) {
        this.scheduleService = scheduleService;
    }

    @Override
    public String getCommandName() {
        return "tomorrow";
    }

    @Override
    public String execute(String[] args) {
        if (args.length < 2) {
            return "⚠️ Укажи номер группы после команды!\nПример: tomorrow 2301";
        }
        return scheduleService.getTomorrowSchedule(args[1]);
    }
}