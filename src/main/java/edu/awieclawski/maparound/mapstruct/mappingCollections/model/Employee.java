package edu.awieclawski.maparound.mapstruct.mappingCollections.model;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class Employee {

    private String firstName;
    private String lastName;

    public Employee(String firstName, String lastName) {
        this.firstName = firstName;
        this.lastName = lastName;
    }

}
