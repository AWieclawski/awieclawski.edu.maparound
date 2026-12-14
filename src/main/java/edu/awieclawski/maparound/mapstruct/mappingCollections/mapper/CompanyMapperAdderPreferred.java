package edu.awieclawski.maparound.mapstruct.mappingCollections.mapper;

import edu.awieclawski.maparound.mapstruct.mappingCollections.dto.CompanyDTO;
import edu.awieclawski.maparound.mapstruct.mappingCollections.model.Company;
import org.mapstruct.CollectionMappingStrategy;
import org.mapstruct.Mapper;

@Mapper(collectionMappingStrategy = CollectionMappingStrategy.ADDER_PREFERRED,
        uses = EmployeeMapper.class)
public interface CompanyMapperAdderPreferred {

    CompanyDTO map(Company company);
}
