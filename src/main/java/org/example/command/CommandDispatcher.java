package org.example.command;

import org.example.service.ScheduleService;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Component
public class CommandDispatcher {

    private final Map<String, BotCommand> commands = new HashMap<>();
    private final ScheduleService scheduleService;

    // Spring сам соберёт все классы, реализующие BotCommand, и передаст их сюда в виде списка!
    public CommandDispatcher(List<BotCommand> commandList, ScheduleService scheduleService) {
        this.scheduleService = scheduleService;
        for (BotCommand cmd : commandList) {
            commands.put(cmd.getCommandName().toLowerCase(), cmd);
        }
    }

    public String dispatch(String messageText) {
        if (messageText == null || messageText.trim().isEmpty()) {
            return "⚠️ Пустое сообщение. Введи /help для списка команд.";
        }

        // Разбиваем сообщение на слова по одному или нескольким пробелам
        String[] parts = messageText.trim().split("\\s+");
        String firstWord = parts[0].toLowerCase();

        // 1. Проверяем, есть ли команда в нашем словаре (/start, /help, near_lesson, tomorrow, all)
        BotCommand command = commands.get(firstWord);
        if (command != null) {
            return command.execute(parts);
        }

        // 2. Проверяем формат из методички: <ДЕНЬ_НЕДЕЛИ> <НОМЕР_НЕДЕЛИ> <ГРУППА> (например: понедельник 1 2301)
        if (parts.length == 3) {
            return scheduleService.getScheduleForDay(parts[2], parts[0], parts[1]);
        }

        // 3. Если команда не распознана
        return "❓ Неизвестная команда.\nНажми /help, чтобы посмотреть формат запросов.";
    }
}