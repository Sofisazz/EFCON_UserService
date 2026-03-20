package com.example.userservice.dto;

import com.example.userservice.enums.ActivityLevels;
import com.example.userservice.enums.Genders;
import com.example.userservice.enums.Goals;

import lombok.Data;

import java.util.List;

@Data
public class UserDto {
    private int id;
    private String name;
    private String email;
    private String phone;
    private Integer age;
    private Integer height;
    private Integer weight;
    private Genders gender;
    private ActivityLevels activityLevel;
    private Goals goal;
    private List<String> allergies;
    private List<String> unfavoriteFoods;
    private List<String> foodTriggers;
}
