package com.dansmultipro.TMS.repository;

import com.dansmultipro.TMS.model.PicCustomer;
import com.dansmultipro.TMS.model.User;
import io.lettuce.core.dynamic.annotation.Param;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.UUID;

public interface PicCustomerRepository extends JpaRepository<PicCustomer, UUID> {

    boolean existsByPicIdAndCustomerId(UUID picId, UUID customerId);

    void deleteAllByPicIdAndCustomerIdIn(UUID picId, List<UUID> cusIds);

    @Query("""
                select pc.pic
                from PicCustomer pc
                where pc.customer.id = :customerId
            """)
    List<User> findPicsByCustomerId(@Param("customerId") UUID customerId);
}

