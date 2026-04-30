package org.example.contacts_manager.persistence.repository;

import org.example.contacts_manager.persistence.entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<UserEntity, Long> {
    UserEntity findUserEntityByNumber(String number);
}
