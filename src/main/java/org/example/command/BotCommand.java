package org.example.command;

public interface BotCommand {
    // Возвращает ключевое слово команды (например, "/start" или "tomorrow")
    String getCommandName();

    // Выполняет логику команды и возвращает готовый текст ответа для пользователя
    String execute(String[] args);
}
