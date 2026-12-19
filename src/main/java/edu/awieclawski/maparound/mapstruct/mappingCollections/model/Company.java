package edu.awieclawski.maparound.mapstruct.mappingCollections.model;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Setter
@Getter
public class Company {

    private List<Employee> employees;

}
