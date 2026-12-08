package org.example.command;

import org.springframework.stereotype.Component;

@Component
public class StartCommand implements BotCommand {

    @Override
    public String getCommandName() {
        return "/start";
    }

    @Override
    public String execute(String[] args) {
        return "👋 Привет! Я бот с расписанием СПбГЭТУ «ЛЭТИ».\n\n" +
                "Я помогу узнать расписание пар для любой группы.\n" +
                "Нажми «Помощь» или введи /help, чтобы посмотреть доступные команды.";
    }
}