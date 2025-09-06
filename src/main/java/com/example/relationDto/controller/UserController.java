package com.example.relationDto.controller;

import com.example.relationDto.dto.user.UserDetailDTO;
import com.example.relationDto.dto.user.UserRequestDTO;
import com.example.relationDto.service.impl.UserServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
public class UserController {
    private final UserServiceImpl userService;

    @Autowired
    public UserController(UserServiceImpl userService) {
        this.userService = userService;
    }

    @GetMapping("/users")
    public ResponseEntity<List<UserDetailDTO>> findAll() {
        return ResponseEntity.ok(userService.findAll());
    }

    @GetMapping("/user/{id}")
    public ResponseEntity<UserDetailDTO> findById(@PathVariable long id) {
        try {
            return ResponseEntity.ok(userService.findById(id));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping("/user")
    public ResponseEntity<UserDetailDTO> create(@RequestBody UserRequestDTO userRequestDTO) {
        try {
            UserDetailDTO userDTO = userService.create(userRequestDTO);
            URI location = URI.create("/user/" + userDTO.getId());
            return ResponseEntity.created(location).build();
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @PutMapping("/user/{id}")
    public ResponseEntity<UserDetailDTO> update(@PathVariable long id, @RequestBody UserRequestDTO userRequestDTO) {
        try {
            return ResponseEntity.ok(userService.update(id, userRequestDTO));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/user/{id}")
    public ResponseEntity<Void> delete(@PathVariable long id) {
        try {
            userService.delete(id);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
}
