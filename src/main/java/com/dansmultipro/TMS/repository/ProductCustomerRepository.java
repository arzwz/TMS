package com.dansmultipro.TMS.repository;

import com.dansmultipro.TMS.model.ProductCustomer;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface ProductCustomerRepository extends JpaRepository<ProductCustomer, UUID> {

    boolean existsByProductIdAndCustomerId(UUID idP, UUID idC);

    void deleteAllByCustomerIdAndProductIdIn(UUID customerId, List<UUID> productIds);

}
