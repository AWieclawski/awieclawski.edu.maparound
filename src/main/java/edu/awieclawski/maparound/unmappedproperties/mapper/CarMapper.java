package edu.awieclawski.maparound.unmappedproperties.mapper;

import edu.awieclawski.maparound.unmappedproperties.dto.CarDTO;
import edu.awieclawski.maparound.unmappedproperties.entity.Car;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface CarMapper {
    CarMapper INSTANCE = Mappers.getMapper(CarMapper.class);

    CarDTO carToCarDTO(Car car);
}