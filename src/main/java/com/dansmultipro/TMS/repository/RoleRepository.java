package com.dansmultipro.TMS.repository;

import com.dansmultipro.TMS.model.Role;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface RoleRepository extends JpaRepository<Role, UUID> {

}
