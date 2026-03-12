package com.iuova.iuova_backend.repository;

import com.iuova.iuova_backend.model.entity.ClientProfile;
import com.iuova.iuova_backend.model.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ClientProfileRepository extends JpaRepository<ClientProfile, Long> {

    Optional<ClientProfile> findByUser(User user);
}