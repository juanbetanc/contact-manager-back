package org.example.contacts_manager.domain.serviceImpl;

import lombok.RequiredArgsConstructor;
import org.example.contacts_manager.domain.dto.request.UserRequestDTO;
import org.example.contacts_manager.domain.dto.response.UserResponseDTO;
import org.example.contacts_manager.domain.exceptions.UserNotFoundException;
import org.example.contacts_manager.domain.service.UsuarioService;
import org.example.contacts_manager.persistence.entity.UserEntity;
import org.example.contacts_manager.persistence.mapper.UserMapper;
import org.example.contacts_manager.persistence.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UsuarioService {
    private final UserRepository userRepository;
    private final UserMapper userMapper;

    public UserResponseDTO save(UserRequestDTO userRequestDTO){
        UserEntity user = UserEntity.builder()
                .firstName(userRequestDTO.firstName())
                .lastName(userRequestDTO.lastName())
                .email(userRequestDTO.email())
                .number(userRequestDTO.number())
                .password(userRequestDTO.password())
                .build();

        return this.userMapper.toDto(this.userRepository.save(user));
    }

    public List<UserResponseDTO> getAll(){
        return userRepository.findAll().stream()
                .map(userMapper::toDto)
                .toList();
    }

    public UserResponseDTO getById(Long id){
        UserEntity user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("No se encontró el usuario con el id " + id));

        return userMapper.toDto(user);
    }

    @Override
    public UserResponseDTO update(Long id, UserRequestDTO userRequestDTO) {
        UserEntity user = userRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException("No se encontró el usuario con el id " + id));

        user.setFirstName(userRequestDTO.firstName());
        user.setLastName(userRequestDTO.lastName());
        user.setEmail(userRequestDTO.email());
        user.setNumber(userRequestDTO.number());

        UserEntity saved = userRepository.save(user);
        return this.userMapper.toDto(saved);
    }

    @Override
    public void delete(Long id) {
        UserEntity user = userRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException("No se encontró el usuario con el id " + id));

        userRepository.delete(user);
    }
}
