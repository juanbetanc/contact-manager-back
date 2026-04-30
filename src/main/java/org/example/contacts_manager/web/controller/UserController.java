package org.example.contacts_manager.web.controller;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.example.contacts_manager.domain.dto.request.UserRequestDTO;
import org.example.contacts_manager.domain.dto.response.UserResponseDTO;
import org.example.contacts_manager.domain.serviceImpl.UserServiceImpl;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user")
@AllArgsConstructor
public class UserController {
    private final UserServiceImpl userService;

    @PostMapping()
    public ResponseEntity<UserResponseDTO> save(
            @Valid @RequestBody UserRequestDTO userRequestDTO
            ){
        System.out.println(userRequestDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(this.userService.save(userRequestDTO));
    }

    @GetMapping()
    public ResponseEntity<List<UserResponseDTO>> getAll(){
        return ResponseEntity.ok(userService.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserResponseDTO> getById(
            @PathVariable Long id
    ){
        return ResponseEntity.ok(userService.getById(id));
    }
}
