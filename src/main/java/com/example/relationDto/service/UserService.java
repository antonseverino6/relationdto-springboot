package com.example.relationDto.service;

import com.example.relationDto.dto.user.UserDetailDTO;
import com.example.relationDto.dto.user.UserRequestDTO;
import org.springframework.stereotype.Service;

import java.util.List;


public interface UserService {
    UserDetailDTO create(UserRequestDTO userRequestDTO);
    List<UserDetailDTO> findAll();
    UserDetailDTO findById(long id);
    UserDetailDTO update(long id, UserRequestDTO userRequestDTO);
    void delete(long id);
}
