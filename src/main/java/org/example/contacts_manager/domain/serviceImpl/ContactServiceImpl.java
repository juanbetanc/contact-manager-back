package org.example.contacts_manager.domain.serviceImpl;

import lombok.RequiredArgsConstructor;
import org.example.contacts_manager.domain.dto.request.ContactRequestDTO;
import org.example.contacts_manager.domain.dto.response.ContactResponseDTO;
import org.example.contacts_manager.domain.exceptions.ContactNotFoundException;
import org.example.contacts_manager.domain.exceptions.UserNotFoundException;
import org.example.contacts_manager.domain.service.ContactService;
import org.example.contacts_manager.persistence.entity.ContactEntity;
import org.example.contacts_manager.persistence.entity.UserEntity;
import org.example.contacts_manager.persistence.mapper.ContactMapper;
import org.example.contacts_manager.persistence.repository.ContactRepository;
import org.example.contacts_manager.persistence.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ContactServiceImpl implements ContactService {

    private final ContactRepository contactRepository;
    private final UserRepository userRepository;
    private final ContactMapper contactMapper;

    /*
    *  Servicio para guardar un nuevo contacto. Pide el numero de telefono del contacto y guarda la
    *  relación con el usuario correspondiente al id otorgado.
    *
    */
    @Override
    public ContactResponseDTO save(ContactRequestDTO contactRequestDTO) {
        UserEntity ownerUser = userRepository.findById(contactRequestDTO.ownerUserId())
                .orElseThrow(() -> new UserNotFoundException(
                        "No se encontró el usuario con el id " + contactRequestDTO.ownerUserId())
                );

        UserEntity contactUser = userRepository.findUserEntityByNumber(contactRequestDTO.contactUserNumber());

        ContactEntity contact = ContactEntity.builder()
                .ownerUser(ownerUser)
                .contactUser(contactUser)
                .alias(contactRequestDTO.alias())
                .build();

        return this.contactMapper.toDto(this.contactRepository.save(contact));
    }

    @Override
    public List<ContactResponseDTO> getAll() {
        return this.contactRepository.findAll()
                .stream()
                .map(contactMapper::toDto)
                .toList();
    }

    @Override
    public ContactResponseDTO getById(Long id) {
        ContactEntity contact = this.contactRepository.findById(id)
                .orElseThrow(() -> new ContactNotFoundException("No se encontró el contacto"));

        return this.contactMapper.toDto(contact);
    }

    @Override
    public List<ContactResponseDTO> getByOwnerUserId(Long id) {
        return this.contactRepository.findByOwnerUser_Id(id)
                .stream()
                .map(contactMapper::toDto)
                .toList();
    }

    @Override
    public ContactResponseDTO update(Long id, ContactRequestDTO contactRequestDTO) {
        ContactEntity contact = this.contactRepository.findById(id)
                .orElseThrow(() -> new ContactNotFoundException("No se encontró el contacto con el id" + id));

        contact.setAlias(contactRequestDTO.alias());

        ContactEntity saved = this.contactRepository.save(contact);
        return contactMapper.toDto(saved);
    }

    @Override
    public void delete(Long id) {
        ContactEntity contact = this.contactRepository.findById(id)
                .orElseThrow(() -> new ContactNotFoundException("No se encontró el contacto con el id" + id));

        contactRepository.delete(contact);
    }
}
