package edu.awieclawski.maparound.mapstruct.mappingCollections.mapper;

import edu.awieclawski.maparound.mapstruct.mappingCollections.dto.CompanyDTO;
import edu.awieclawski.maparound.mapstruct.mappingCollections.model.Company;
import org.mapstruct.Mapper;

@Mapper(uses = edu.awieclawski.maparound.mapstruct.mappingCollections.mapper.EmployeeMapper.class)
public interface CompanyMapper {

    CompanyDTO map(Company company);
}
