package edu.awieclawski.maparound.mapper;

import edu.awieclawski.maparound.dto.SimpleSource;
import edu.awieclawski.maparound.entity.SimpleDestination;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
public class SimpleDestinationMapperUsingInjectedIntegrationTest {

    @Autowired
    private SimpleDestinationMapperUsingInjectedService mapper;

    @Test
    public void givenSourceToDestination_whenMaps_thenNameEnriched() {
        // Given
        SimpleSource source = new SimpleSource();
        source.setName("Bob");
        source.setDescription("The Builder");

        // When
        SimpleDestination destination = mapper.sourceToDestination(source);

        // Then
        assertThat(destination).isNotNull();
        assertThat(destination.getName()).isEqualTo("-:: Bob ::-");
        assertThat(destination.getDescription()).isEqualTo("The Builder");
    }
}
