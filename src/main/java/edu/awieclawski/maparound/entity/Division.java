package edu.awieclawski.maparound.entity;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class Division {

    public Division() {
    }

    public Division(int id, String name) {
        super();
        this.id = id;
        this.name = name;
    }

    private int id;
    private String name;

}
