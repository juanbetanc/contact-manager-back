package org.example.contacts_manager.domain.service;

import org.example.contacts_manager.domain.dto.request.ContactRequestDTO;
import org.example.contacts_manager.domain.dto.response.ContactResponseDTO;

import java.util.List;
import java.util.Optional;

public interface ContactService {
    ContactResponseDTO save(ContactRequestDTO contactRequestDTO);
    List<ContactResponseDTO> getAll();
    ContactResponseDTO getById(Long id);
    List<ContactResponseDTO> getByOwnerUserId(Long id);

    ContactResponseDTO update(Long id, ContactRequestDTO contactRequestDTO);
    void delete(Long id);
}
