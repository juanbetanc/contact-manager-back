package org.example.contacts_manager.web.controller;

import lombok.RequiredArgsConstructor;
import org.example.contacts_manager.domain.dto.request.ContactRequestDTO;
import org.example.contacts_manager.domain.dto.response.ContactResponseDTO;
import org.example.contacts_manager.domain.service.ContactService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/contact")

@RequiredArgsConstructor
public class ContactController {
    private final ContactService contactService;

    @PostMapping()
    public ResponseEntity<ContactResponseDTO> save(
            @RequestBody ContactRequestDTO contactRequestDTO
    ){
        return ResponseEntity.status(HttpStatus.CREATED).body(
                this.contactService.save(contactRequestDTO)
        );
    }

    @GetMapping()
    public ResponseEntity<List<ContactResponseDTO>> getAll(){
        return ResponseEntity.ok(this.contactService.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ContactResponseDTO> getById(@PathVariable Long id){
        return ResponseEntity.ok(this.contactService.getById(id));
    }

    @GetMapping("/user/{id}")
    public ResponseEntity<List<ContactResponseDTO>> getByOwnerUserId(@PathVariable Long id){
        return ResponseEntity.ok(this.contactService.getByOwnerUserId(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ContactResponseDTO> update(
            @PathVariable Long id,
            @RequestBody ContactRequestDTO contactRequestDTO
    ){
        return ResponseEntity.ok(this.contactService.update(id, contactRequestDTO));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id){
        contactService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
