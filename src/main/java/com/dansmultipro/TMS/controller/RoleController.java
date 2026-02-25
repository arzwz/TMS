package com.dansmultipro.TMS.controller;

import com.dansmultipro.TMS.dto.role.RoleResponseDto;
import com.dansmultipro.TMS.service.RoleService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("roles")
public class RoleController {
    private final RoleService roleService;

    public RoleController(RoleService roleService) {
        this.roleService = roleService;
    }

    @GetMapping
    public ResponseEntity<List<RoleResponseDto>> getALlRole() {
        List<RoleResponseDto> responseDto = roleService.getAll();
        return new ResponseEntity<>(responseDto, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<RoleResponseDto> getRoleById(@PathVariable String id) {
        RoleResponseDto responseDto = roleService.getById(UUID.fromString(id));
        return new ResponseEntity<>(responseDto, HttpStatus.OK);
    }
}
