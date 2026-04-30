package org.example.contacts_manager.persistence.mapper;

import org.example.contacts_manager.domain.dto.response.UserResponseDTO;
import org.example.contacts_manager.persistence.entity.UserEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface UserMapper {

    @Mapping(source = "id", target = "id")
    @Mapping(source = "firstName", target = "firstName")
    @Mapping(source = "lastName", target = "lastName")
    @Mapping(source = "number", target = "number")
    @Mapping(source = "email", target = "email")
    @Mapping(source = "createdAt", target = "createdAt")
    UserResponseDTO toDto(UserEntity user);
}
