package com.example.userservice.service;

import com.example.userservice.dto.UserDto;

import java.util.List;

public interface UserService {

    List<UserDto> findAllUsers();
    UserDto findUserById (int id);
    UserDto createUser (UserDto userDto);
    UserDto updateUser (int id, UserDto userDto);
    void deleteUserById (int id);
}
