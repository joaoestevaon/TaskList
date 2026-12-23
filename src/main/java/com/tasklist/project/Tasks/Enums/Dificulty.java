package com.tasklist.project.Tasks.Enums;

public enum Dificulty {
    EASY("Will be ready in some minutes"),
    MEDIUM("Maybe take some hours"),
    HARD("Will take at least a day to finish");

    String desc;

    Dificulty(String desc) {
        this.desc = desc;
    }
}
