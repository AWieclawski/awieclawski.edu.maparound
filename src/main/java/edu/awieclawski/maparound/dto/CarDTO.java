package edu.awieclawski.maparound.dto;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@RequiredArgsConstructor
public class CarDTO {
    private long id;
    private String name;
    private FuelType fuelType;

    public CarDTO(long id, String name) {
        this.id = id;
        this.name = name;
    }

    public CarDTO(CarDTO car, FuelType fuelType) {
        this.id = car.id;
        this.name = car.name;
        this.fuelType = fuelType;
    }
}
