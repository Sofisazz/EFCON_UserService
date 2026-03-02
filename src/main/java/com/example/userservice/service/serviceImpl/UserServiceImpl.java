package com.example.userservice.service.serviceImpl;

import com.example.userservice.dto.UserDto;
import com.example.userservice.dto.mapping.UserMapping;
import com.example.userservice.entity.User;
import com.example.userservice.exceptions.ExistsUserException;
import com.example.userservice.exceptions.MissingUserException;
import com.example.userservice.exceptions.UpdateUserException;
import com.example.userservice.repository.UserRepository;
import com.example.userservice.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@RequiredArgsConstructor
@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final UserMapping userMapping;

    @Override
    public List<UserDto> findAllUsers() {
        return userRepository.findAll().stream().map(userMapping::toDto).toList();
    }

    @Override
    public UserDto findUserById(int id) {
        return userRepository.findById(id).map(userMapping::toDto)
                .orElseThrow(() -> new MissingUserException("Пользователя id " + id + " не существует"));
    }

    @Override
    public UserDto createUser (UserDto userDto) {
        if(userRepository.existsByEmail(userDto.getEmail())) {
            throw new ExistsUserException("Пользователь с email '" + userDto.getEmail() + "' существует", "Email");
        }

        if(userRepository.existsByPhone(userDto.getPhone())) {
            throw new ExistsUserException("Пользователь с телефоном '" + userDto.getPhone() + "' существует", "Phone");
        }

        User user = userMapping.toEntity(userDto);
        return userMapping.toDto(userRepository.save(user));
    }

    @Override
    public UserDto updateUser (int id, UserDto userDto) {

        User receivedUser = userRepository.findById(id).orElseThrow(() -> new MissingUserException("Пользователя id " + id + " не существует"));

        existUserByEmail(userDto.getEmail(), id);
        existUserByPhone(userDto.getPhone(), id);
        User newUser = refreshUser(receivedUser, userDto);

        return userMapping.toDto(userRepository.save(newUser));
    }

    @Override
    public void deleteUserById (int id) {
        if(userRepository.existsById(id)) {
            userRepository.deleteById(id);
        } else throw new MissingUserException("Пользователя id: " + id + " не существует");
    }


    private void existUserByEmail(String email, int id) {
        if(userRepository.existsByEmail(email)) {
            User existingUserWithEmail = userRepository.findByEmail(email).orElseThrow();

            if(existingUserWithEmail.getId() != id) {
                throw new UpdateUserException("Пользователь с email '" + email + "' существует");
            }
        }
    }

    private void existUserByPhone(String phone, int id) {
        if(userRepository.existsByPhone(phone)) {
            User existingUserWithPhone = userRepository.findByPhone(phone).orElseThrow();

            if(existingUserWithPhone.getId() != id) {
                throw new UpdateUserException("Пользователь с телефоном '" + phone + "' существует");
            }
        }
    }

    private User refreshUser(User user, UserDto userDto){
        user.setName(userDto.getName());
        user.setEmail(userDto.getEmail());
        user.setPhone(userDto.getPhone());
        user.setAge(userDto.getAge());
        user.setHeight(userDto.getHeight());
        user.setGender(userDto.getGender());
        user.setActivityLevel(userDto.getActivityLevel());
        user.setGoal(userDto.getGoal());
        user.setAllergies(userDto.getAllergies());
        user.setUnfavoriteFoods(userDto.getUnfavoriteFoods());
        user.setFoodTriggers(userDto.getFoodTriggers());

        return user;
    }
}
