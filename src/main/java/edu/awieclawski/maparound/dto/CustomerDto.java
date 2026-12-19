package edu.awieclawski.maparound.dto;

import lombok.Getter;

@Getter
public class CustomerDto {

    private String forename;
    private String surname;

    public CustomerDto setForename(String forename) {
        this.forename = forename;
        return this;
    }

    public CustomerDto setSurname(String surname) {
        this.surname = surname;
        return this;
    }
}
