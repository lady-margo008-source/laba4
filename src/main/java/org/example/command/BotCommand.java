package org.example.command;

public interface BotCommand {
    String getCommandName();

    String execute(String[] args);
}
