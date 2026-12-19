package edu.awieclawski.maparound.entity;

import lombok.Getter;

@Getter
public class Customer {

    private String firstName;
    private String lastName;

    public Customer setFirstName(String firstName) {
        this.firstName = firstName;
        return this;
    }

    public Customer setLastName(String lastName) {
        this.lastName = lastName;
        return this;
    }
}
