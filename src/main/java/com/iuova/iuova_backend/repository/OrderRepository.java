package com.iuova.iuova_backend.repository;

import com.iuova.iuova_backend.model.entity.ClientProfile;
import com.iuova.iuova_backend.model.entity.Order;
import com.iuova.iuova_backend.model.entity.VendorProfile;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface OrderRepository extends JpaRepository<Order, Long> {

    List<Order> findByClient(ClientProfile client);

    List<Order> findByVendor(VendorProfile vendor);
}