package org.example.contacts_manager.persistence.mapper;

import org.example.contacts_manager.domain.dto.response.ContactResponseDTO;
import org.example.contacts_manager.persistence.entity.ContactEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ContactMapper {

    @Mapping(source = "id", target = "id")
    @Mapping(source = "ownerUser", target = "ownerUser")
    @Mapping(source = "contactUser", target = "contactUser")
    @Mapping(source = "alias", target = "alias")
    @Mapping(source = "createdAt", target = "createdAt")
    ContactResponseDTO toDto(ContactEntity contact);
}
