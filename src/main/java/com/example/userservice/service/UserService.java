package com.example.userservice.service;

import com.example.userservice.entity.User;
import com.example.userservice.exceptions.MissingUserException;
import com.example.userservice.exceptions.ExistsUserException;
import com.example.userservice.exceptions.UpdateUserException;
import com.example.userservice.repository.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {
    @Autowired
    private UserRepo userRepo;

    public List<User> findAllUsers() {
        return userRepo.findAll();
    }

    public User findUserById (int id) {
        return userRepo.findById(id).orElseThrow(() -> new MissingUserException("Пользователя id " + id + " не существует"));
    }

    public User createUser (User user) {
        if(userRepo.existsByEmail(user.getEmail())) {
            throw new ExistsUserException("Пользователь с email '" + user.getEmail() + "' существует", "Email");
        }

        if(userRepo.existsByPhone(user.getPhone())) {
            throw new ExistsUserException("Пользователь с телефоном '" + user.getPhone() + "' существует", "Phone");
        }

        return userRepo.save(user);
    }

    public User updateUser (User user) {
        if(!userRepo.existsById(user.getUserId())) {
            throw new MissingUserException("Пользователя id: " + user.getUserId() + " не существует");
        }

        if(userRepo.existsByEmail(user.getEmail())) {
            User existingUserWithEmail = userRepo.findByEmail(user.getEmail()).orElseThrow();

            if(existingUserWithEmail.getUserId() != user.getUserId())
                throw new UpdateUserException("Пользователь с email '" + user.getEmail() + "' существует");
        }

        if(userRepo.existsByPhone(user.getPhone())) {
            User existingUserWithPhone = userRepo.findByPhone(user.getPhone()).orElseThrow();

            if(existingUserWithPhone.getUserId() != user.getUserId())
                throw new UpdateUserException("Пользователь с телефоном '" + user.getPhone() + "' существует");
        }

        return userRepo.save(user);
    }

    public void deleteUserById (int id) {
        if(userRepo.existsById(id)) {
            userRepo.deleteById(id);
        } else throw new MissingUserException("Пользователя id: " + id + " не существует");
    }
}