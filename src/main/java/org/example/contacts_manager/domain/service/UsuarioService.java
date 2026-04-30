package org.example.contacts_manager.domain.service;

import org.example.contacts_manager.domain.dto.request.UserRequestDTO;
import org.example.contacts_manager.domain.dto.response.UserResponseDTO;

import java.util.List;

public interface UsuarioService {
    UserResponseDTO save(UserRequestDTO userRequestDTO);
    List<UserResponseDTO> getAll();
    UserResponseDTO getById(Long id);
    UserResponseDTO update(Long id, UserRequestDTO userRequestDTO);
    void delete(Long id);
}
