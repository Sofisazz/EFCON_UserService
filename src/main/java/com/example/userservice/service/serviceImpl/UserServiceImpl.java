package com.example.userservice.service.serviceImpl;

import com.example.userservice.dto.UserDto;
import com.example.userservice.dto.UserRestrictionsDto;
import com.example.userservice.dto.mapping.UserMapping;
import com.example.userservice.dto.mapping.UserRestrictionsMapper;
import com.example.userservice.entity.User;
import com.example.userservice.exceptions.ExistsUserException;
import com.example.userservice.exceptions.MissingUserException;
import com.example.userservice.repository.UserRepository;
import com.example.userservice.service.UserService;
import com.example.userservice.specification.providers.UserSpecificationManager;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;

@RequiredArgsConstructor
@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final UserMapping userMapping;
    private final UserRestrictionsMapper userRestrictionsMapper;
    private final UserSpecificationManager userSpecificationManager;

    @Override
    public Page<UserDto> findAllUsers(Map<String, String> criteria, Pageable pageable) {
        criteria.remove("offset");
        criteria.remove("limit");
        criteria.remove("sortName");

        Specification<User> spec = Specification.unrestricted();

        for (Map.Entry<String, String> entry : criteria.entrySet()) {
            Specification<User> sp = userSpecificationManager.get(entry.getKey(), List.of(entry.getValue().split(",")));
            spec = spec.and(sp);
        }

        return userRepository.findAll(spec,pageable).map(userMapping::toDto);
    }

    @Override
    public UserDto findUserById(int id) {
        return userRepository.findById(id).map(userMapping::toDto)
                .orElseThrow(() -> new MissingUserException("Пользователя id " + id + " не существует"));
    }

    @Transactional
    @Override
    public UserDto createUser (UserDto userDto) {
        existUserByEmail(userDto.getEmail(), userDto.getId());
        existUserByPhone(userDto.getPhone(), userDto.getId());

        User user = userMapping.toEntity(userDto);
        return userMapping.toDto(userRepository.save(user));
    }

    @Transactional
    @Override
    public UserDto updateUser (int id, UserDto userDto) {

        User receivedUser = userRepository.findById(id).orElseThrow(() -> new MissingUserException("Пользователя id " + id + " не существует"));

        existUserByEmail(userDto.getEmail(), id);
        existUserByPhone(userDto.getPhone(), id);
        userMapping.updateFromDto(userDto, receivedUser);

        return userMapping.toDto(userRepository.save(receivedUser));
    }

    @Transactional
    @Override
    public void deleteUserById (int id) {
        if(userRepository.existsById(id)) {
            userRepository.deleteById(id);
        } else throw new MissingUserException("Пользователя id: " + id + " не существует");
    }

    @Override
    public UserRestrictionsDto findUserRestrictions(int id) {
        User receivedUser = userRepository.findById(id)
                .orElseThrow(() -> new MissingUserException("Пользователя id " + id + " не существует"));

        return userRestrictionsMapper.toDto(receivedUser);
    }

    @Override
    public boolean checkUserExists(int id) {
        return userRepository.existsById(id);
    }


    private void existUserByEmail(String email, Integer id) {
        userRepository.findByEmail(email).ifPresent(user -> {
            if (id == null || user.getId() != id) {
                throw new ExistsUserException("Пользователь с email '" + email + "' существует", "Email");
            }
        });
    }

    private void existUserByPhone(String phone, Integer id) {
        userRepository.findByPhone(phone).ifPresent(user -> {
                    if (id == null || user.getId() != id) {
                        throw new ExistsUserException("Пользователь с телефоном '" + phone + "' существует", "Phone");
                    }
        });
    }
}