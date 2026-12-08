package org.example;

import org.example.command.CommandDispatcher;
import org.example.keyboard.KeyboardFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.telegram.telegrambots.bots.TelegramLongPollingBot;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;

@Service
public class ScheduleBot extends TelegramLongPollingBot {

    private final String botName;
    private final CommandDispatcher commandDispatcher;
    private final KeyboardFactory keyboardFactory;

    public ScheduleBot(@Value("${telegram.token}") String botToken,
                       @Value("${telegram.botName}") String botName,
                       CommandDispatcher commandDispatcher,
                       KeyboardFactory keyboardFactory) {
        super(botToken);
        this.botName = botName;
        this.commandDispatcher = commandDispatcher;
        this.keyboardFactory = keyboardFactory;
    }

    @Override
    public String getBotUsername() {
        return botName;
    }

    @Override
    public void onUpdateReceived(Update update) {
        if (update.hasMessage() && update.getMessage().hasText()) {
            String messageText = update.getMessage().getText();
            long chatId = update.getMessage().getChatId();

            String reply = commandDispatcher.dispatch(messageText);
            sendNotification(chatId, reply);
        }
    }

    private void sendNotification(long chatId, String text) {
        SendMessage message = new SendMessage();
        message.setChatId(String.valueOf(chatId));
        message.setText(text);
        message.setReplyMarkup(keyboardFactory.createMainMenu("5353"));

        try {
            execute(message);
        } catch (TelegramApiException e) {
            e.printStackTrace();
        }
    }
}