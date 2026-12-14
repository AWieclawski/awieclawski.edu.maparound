package edu.awieclawski.maparound.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import edu.awieclawski.maparound.dto.CarDTO;
import edu.awieclawski.maparound.entity.Car;

@Mapper
public interface CarMapper {
    
    CarMapper INSTANCE = Mappers.getMapper(CarMapper.class);
    
    CarDTO carToCarDTO(Car car);
}
