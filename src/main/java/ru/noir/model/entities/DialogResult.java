package ru.noir.model.entities;

import ru.noir.model.Item.Item;


//В ходе диалога с NPC будет собираться результат опроса NPC
public record DialogResult(String message, boolean isLieFound, Item foundClue) {
    public static DialogResult info(String message){
        return new DialogResult(message, false, null);
    }

    public static DialogResult warning(String message){
        return new DialogResult(message, true, null);
    }
}
