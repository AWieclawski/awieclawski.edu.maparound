package edu.awieclawski.maparound.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import edu.awieclawski.maparound.dto.CustomerDto;
import edu.awieclawski.maparound.entity.Customer;

@Mapper
public interface CustomerDtoMapper {

    @Mapping(source = "firstName", target = "forename")
    @Mapping(source = "lastName", target = "surname")
    CustomerDto from(Customer customer);
}
