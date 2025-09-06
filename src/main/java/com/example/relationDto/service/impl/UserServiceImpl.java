package com.example.relationDto.service.impl;

import com.example.relationDto.dto.user.UserDetailDTO;
import com.example.relationDto.dto.user.UserRequestDTO;
import com.example.relationDto.model.User;
import com.example.relationDto.repository.UserRepository;
import com.example.relationDto.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    @Autowired
    public UserServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    private UserDetailDTO mapToDto(User user) {
        return UserDetailDTO.builder()
                .id(user.getId())
                .name(user.getName())
                .email(user.getEmail())
                .orders(user.getOrders())
                .build();
    }

    private User mapToEntity(UserRequestDTO userRequestDTO) {
        return User.builder()
                .name(userRequestDTO.getName())
                .email(userRequestDTO.getEmail())
                .password(userRequestDTO.getPassword())
                .build();
    }

    @Override
    public UserDetailDTO create(UserRequestDTO userRequestDTO) {
        User user = mapToEntity(userRequestDTO);
        User savedUser = userRepository.save(user);
        return mapToDto(savedUser);
    }

    @Override
    public List<UserDetailDTO> findAll() {
        return userRepository.findAll().stream().map(this::mapToDto).collect(Collectors.toList());
    }

    @Override
    public UserDetailDTO findById(long id) {
        return userRepository.findById(id).map(this::mapToDto).orElseThrow(() -> new RuntimeException("User not found"));
    }

    @Override
    public UserDetailDTO update(long id, UserRequestDTO userRequestDTO) {
        User user = userRepository.findById(id).orElseThrow(() -> new RuntimeException("User not found"));

        user.setName(userRequestDTO.getName());
        user.setEmail(userRequestDTO.getEmail());
        user.setPassword(userRequestDTO.getPassword());

        userRepository.save(user);

        return mapToDto(user);
    }

    @Override
    public void delete(long id) {
        if (!userRepository.existsById(id)) {
            throw new RuntimeException("User not found");
        }

        userRepository.deleteById(id);
    }
}
