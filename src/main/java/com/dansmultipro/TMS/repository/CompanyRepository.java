package com.dansmultipro.TMS.repository;


import com.dansmultipro.TMS.model.Company;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface CompanyRepository extends JpaRepository<Company, UUID> {

    boolean existsByName(String name);

    ;
}

