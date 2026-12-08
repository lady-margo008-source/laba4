package org.example.command;

import org.springframework.stereotype.Component;

@Component
public class HelpCommand implements BotCommand {

    @Override
    public String getCommandName() {
        return "/help";
    }

    @Override
    public String execute(String[] args) {
        return "📖 Доступные команды:\n\n" +
                "1️⃣ Ближайшая пара:\n" +
                "near_lesson <номер_группы>\n" +
                "Пример: near_lesson 2301\n\n" +
                "2️⃣ Расписание на завтра:\n" +
                "tomorrow <номер_группы>\n" +
                "Пример: tomorrow 2301\n\n" +
                "3️⃣ Расписание на конкретный день и неделю (1 — нечётная, 2 — чётная):\n" +
                "<день_недели> <номер_недели> <номер_группы>\n" +
                "Пример: понедельник 1 2301\n\n" +
                "4️⃣ Полное расписание группы:\n" +
                "all <номер_группы>\n" +
                "Пример: all 2301";
    }
}