package edu.awieclawski.maparound.mapper.unmappedproperties;

import edu.awieclawski.maparound.unmappedproperties.dto.CarDTO;
import edu.awieclawski.maparound.unmappedproperties.entity.Car;
import edu.awieclawski.maparound.unmappedproperties.mapper.CarMapper;
import org.junit.jupiter.api.Test;


import static org.assertj.core.api.Assertions.assertThat;

public class CarMapperUnitTest {

    @Test
    public void givenCarEntitytoCar_whenMaps_thenCorrect() {
        Car entity = new Car();
        entity.setId(1);
        entity.setName("Toyota");

        CarDTO carDto = CarMapper.INSTANCE.carToCarDTO(entity);

        assertThat(carDto.getId()).isEqualTo(entity.getId());
        assertThat(carDto.getName()).isEqualTo(entity.getName());
    }
}
