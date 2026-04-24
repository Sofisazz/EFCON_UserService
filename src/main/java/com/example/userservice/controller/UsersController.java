package com.example.userservice.controller;

import com.example.userservice.dto.UserDto;
import com.example.userservice.dto.UserRestrictionsDto;
import com.example.userservice.service.UserService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/v1/users")
public class UsersController {

    private final UserService userService;

    @GetMapping()
    public Page<UserDto> getAllUsers(@RequestParam(required = false)  Map<String,String> criteria,
                                     @RequestParam(value = "offset", defaultValue = "0") @Min(0) Integer offset,
                                     @RequestParam(value = "limit", defaultValue = "10") @Min(1) @Max(100) Integer limit,
                                     @RequestParam(value = "sortName", defaultValue = "name") String  sortName) {
        return userService.findAllUsers(criteria, PageRequest.of(offset, limit, Sort.by(sortName)));
    }

    @GetMapping("/{id}")
    public UserDto getUser(@PathVariable int id) {
        return userService.findUserById(id);
    }

    @PostMapping()
    public UserDto createUser(@Valid @RequestBody UserDto userDto) {
        return userService.createUser(userDto);
    }

    @PutMapping("/{id}")
    public UserDto changeUser(@PathVariable int id, @Valid @RequestBody UserDto userDto) {
        return userService.updateUser(id, userDto);
    }

    @DeleteMapping("/{id}")
    public void deleteUser(@PathVariable int id)  {
        userService.deleteUserById(id);
    }



    //Feign

    @GetMapping("/{id}/restrictions")
    public UserRestrictionsDto getUserRestrictions(@PathVariable int id) {
        return userService.findUserRestrictions(id);
    }

    @GetMapping("/{id}/exists")
    public boolean checkUserExists(@PathVariable int id) {
        return userService.checkUserExists(id);
    }
}
