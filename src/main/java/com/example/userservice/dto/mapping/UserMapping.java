package com.example.userservice.dto.mapping;

import com.example.userservice.dto.UserDto;
import com.example.userservice.entity.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface UserMapping {

    UserDto toDto(User user);
    User toEntity(UserDto userDto);

    @Mapping(target = "id", ignore = true)
    void updateFromDto(UserDto userDto, @MappingTarget User user);
}
