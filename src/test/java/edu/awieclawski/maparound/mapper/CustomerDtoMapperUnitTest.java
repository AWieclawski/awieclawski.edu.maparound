package edu.awieclawski.maparound.mapper;


import org.junit.jupiter.api.Test;
import org.mapstruct.factory.Mappers;

import edu.awieclawski.maparound.dto.CustomerDto;
import edu.awieclawski.maparound.entity.Customer;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class CustomerDtoMapperUnitTest {

    private CustomerDtoMapper customerDtoMapper = Mappers.getMapper(CustomerDtoMapper.class);

    @Test
    void testGivenCustomer_mapsToCustomerDto() {

        // given
        Customer customer = new Customer().setFirstName("Max")
            .setLastName("Powers");

        // when
        CustomerDto customerDto = customerDtoMapper.from(customer);

        // then
        assertEquals(customerDto.getForename(), customer.getFirstName());
        assertEquals(customerDto.getSurname(), customer.getLastName());
    }
}
