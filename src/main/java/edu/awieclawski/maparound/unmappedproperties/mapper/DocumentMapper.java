package edu.awieclawski.maparound.unmappedproperties.mapper;

import edu.awieclawski.maparound.unmappedproperties.dto.DocumentDTO;
import edu.awieclawski.maparound.unmappedproperties.entity.Document;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface DocumentMapper {

    DocumentMapper INSTANCE = Mappers.getMapper(DocumentMapper.class);

    DocumentDTO documentToDocumentDTO(Document entity);

    Document documentDTOToDocument(DocumentDTO dto);
}