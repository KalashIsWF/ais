package com.example.ais.service;

import com.example.ais.dto.UserDto;
import com.example.ais.exception.NotFoundException;
import com.example.ais.model.User;
import com.example.ais.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;


import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public List<UserDto> getAllUsers() {
        return userRepository.findAll()
                .stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    public Page<UserDto> getAllUsers(Pageable pageable) {
        return userRepository.findAll(pageable)
                .map(this::mapToDto);
    }

    public UserDto getUserById(Long id) {
        return mapToDto(userRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("User not found")));
    }

    public UserDto createUser(UserDto userDto) {
        User user = mapToEntity(userDto);
        return mapToDto(userRepository.save(user));
    }

    public UserDto updateUser(Long id, UserDto userDto) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("User not found"));

        user.setName(userDto.getName());
        user.setEmail(userDto.getEmail());

        return mapToDto(userRepository.save(user));
    }

    public void deleteUser(Long id) {
        userRepository.deleteById(id);
    }

    // === Маппинг ===

    private UserDto mapToDto(User user) {
        return new UserDto(
                user.getId(),
                user.getName(),
                user.getEmail(),
                user.getRole()
        );
    }

    private User mapToEntity(UserDto dto) {
        return new User(
                dto.getName(),
                dto.getEmail(),
                dto.getRole()
        );
    }
}
