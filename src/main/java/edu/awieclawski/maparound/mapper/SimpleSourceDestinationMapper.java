package edu.awieclawski.maparound.mapper;

import edu.awieclawski.maparound.dto.SimpleSource;
import edu.awieclawski.maparound.entity.SimpleDestination;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface SimpleSourceDestinationMapper {

    SimpleDestination sourceToDestination(SimpleSource source);

    SimpleSource destinationToSource(SimpleDestination destination);

}
