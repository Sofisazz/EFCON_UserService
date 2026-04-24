package com.example.userservice.dto.mapping;

import com.example.userservice.dto.UserRestrictionsDto;
import com.example.userservice.entity.User;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface UserRestrictionsMapper {
    UserRestrictionsDto toDto(User user);
    User toEntity(UserRestrictionsDto userRestrictionsDto);

    void updateFromDto(UserRestrictionsDto userRestrictionsDto, @MappingTarget User user);

}
