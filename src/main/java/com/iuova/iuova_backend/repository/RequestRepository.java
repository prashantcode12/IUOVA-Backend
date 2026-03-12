package com.iuova.iuova_backend.repository;

import com.iuova.iuova_backend.model.entity.ClientProfile;
import com.iuova.iuova_backend.model.entity.Request;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface RequestRepository extends JpaRepository<Request, Long> {

    List<Request> findByClient(ClientProfile client);

}