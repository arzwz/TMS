package com.dansmultipro.TMS.controller;

import com.dansmultipro.TMS.dto.CreateResponseDto;
import com.dansmultipro.TMS.dto.DeleteResponseDto;
import com.dansmultipro.TMS.dto.UpdateResponseDto;
import com.dansmultipro.TMS.dto.company.CompanyRequestDto;
import com.dansmultipro.TMS.dto.company.CompanyResponseDto;
import com.dansmultipro.TMS.service.CompanyService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("companies")
public class CompanyController {
    private final CompanyService companyService;

    public CompanyController(CompanyService companyService) {
        this.companyService = companyService;
    }

    @GetMapping
    public ResponseEntity<List<CompanyResponseDto>> getAllCompany() {
        List<CompanyResponseDto> responseDto = companyService.getAll();
        return new ResponseEntity<>(responseDto, HttpStatus.OK);
    }

    @GetMapping("{id}")
    public ResponseEntity<CompanyResponseDto> getByIdCompany(@PathVariable String id) {
        CompanyResponseDto responseDto = companyService.getById(UUID.fromString(id));
        return new ResponseEntity<>(responseDto, HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<CreateResponseDto> createCompany(@RequestBody @Valid CompanyRequestDto requestDto) {
        CreateResponseDto responseDto = companyService.create(requestDto);
        return new ResponseEntity<>(responseDto, HttpStatus.CREATED);
    }

    @PutMapping("{id}")
    public ResponseEntity<UpdateResponseDto> updateCompany(@RequestBody @Valid CompanyRequestDto requestDto, @PathVariable String id) {
        UpdateResponseDto responseDto = companyService.update(UUID.fromString(id), requestDto);
        return new ResponseEntity<>(responseDto, HttpStatus.OK);
    }

    @DeleteMapping("{id}")
    private ResponseEntity<DeleteResponseDto> deleteCompany(@PathVariable String id) {
        DeleteResponseDto responseDto = companyService.delete(UUID.fromString(id));
        return new ResponseEntity<>(responseDto, HttpStatus.OK);
    }
}
