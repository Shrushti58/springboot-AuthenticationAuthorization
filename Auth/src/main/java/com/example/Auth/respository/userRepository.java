package com.example.Auth.respository;

import com.example.Auth.entity.userEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface userRepository extends JpaRepository<userEntity, Long> {
    Optional<userEntity> findByEmail(String email);
}
