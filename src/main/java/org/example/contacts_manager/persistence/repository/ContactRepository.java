package org.example.contacts_manager.persistence.repository;

import org.example.contacts_manager.persistence.entity.ContactEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ContactRepository extends JpaRepository<ContactEntity, Long> {
    List<ContactEntity> findByOwnerUser_Id(Long ownerUserId);
}
