package org.example.keyboard;

import org.springframework.stereotype.Component;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.ReplyKeyboardMarkup;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.buttons.KeyboardRow;

import java.util.ArrayList;
import java.util.List;

@Component
public class KeyboardFactory {

    public ReplyKeyboardMarkup createMainMenu(String defaultGroup) {
        ReplyKeyboardMarkup keyboardMarkup = new ReplyKeyboardMarkup();
        keyboardMarkup.setResizeKeyboard(true); // Делаем кнопки аккуратными по высоте
        keyboardMarkup.setOneTimeKeyboard(false); // Клавиатура остаётся на экране

        List<KeyboardRow> keyboard = new ArrayList<>();

        // Первый ряд кнопок
        KeyboardRow row1 = new KeyboardRow();
        row1.add("near_lesson " + defaultGroup);
        row1.add("tomorrow " + defaultGroup);

        // Второй ряд кнопок
        KeyboardRow row2 = new KeyboardRow();
        row2.add("all " + defaultGroup);
        row2.add("/help");

        keyboard.add(row1);
        keyboard.add(row2);

        keyboardMarkup.setKeyboard(keyboard);
        return keyboardMarkup;
    }
}