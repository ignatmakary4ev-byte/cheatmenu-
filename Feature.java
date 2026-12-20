package com.example.cheatmenu;

public enum Feature {
    FLY("Полёт"),
    SPEED("Скорость"),
    JUMP("Высокий прыжок"),
    NIGHT_VISION("Ночное зрение"),
    HITBOXES("Хитбоксы мобов"),
    XRAY("Рентген");

    public final String title;
    public boolean enabled = false;
    boolean applied = false; // применялась ли функция на прошлом тике

    Feature(String title) {
        this.title = title;
    }
}
