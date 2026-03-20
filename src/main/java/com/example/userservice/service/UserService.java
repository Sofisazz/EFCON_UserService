package com.example.userservice.service;

import com.example.userservice.dto.UserDto;
import com.example.userservice.dto.UserRestrictionsDto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Map;

public interface UserService {

    Page<UserDto> findAllUsers(Map<String,String> criteria, Pageable pageable);
    UserDto findUserById (int id);
    UserDto createUser (UserDto userDto);
    UserDto updateUser (int id, UserDto userDto);
    void deleteUserById (int id);

    UserRestrictionsDto findUserRestrictions(int id);

    boolean checkUserExists(int userId);
}
