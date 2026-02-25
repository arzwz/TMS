package com.dansmultipro.TMS.controller;

import com.dansmultipro.TMS.dto.CreateResponseDto;
import com.dansmultipro.TMS.dto.UpdateResponseDto;
import com.dansmultipro.TMS.dto.productcustomer.ProductCustomerResponseDto;
import com.dansmultipro.TMS.dto.productcustomer.ProductCustomerUpdateDto;
import com.dansmultipro.TMS.service.ProductCustomerService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("product-customers")
public class ProductCustomerController {

    private final ProductCustomerService productCustomerService;

    public ProductCustomerController(
            ProductCustomerService productCustomerService) {
        this.productCustomerService = productCustomerService;
    }

    @GetMapping
    public ResponseEntity<List<ProductCustomerResponseDto>> getAll() {
        List<ProductCustomerResponseDto> responseDtos = productCustomerService.getAll();
        return new ResponseEntity<>(responseDtos, HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<CreateResponseDto> create(@Valid @RequestBody ProductCustomerUpdateDto request) {
        CreateResponseDto responseDto = productCustomerService.create(request);
        return new ResponseEntity<>(responseDto, HttpStatus.CREATED);
    }

    @PutMapping
    public ResponseEntity<UpdateResponseDto> update(@Valid @RequestBody ProductCustomerUpdateDto request) {
        UpdateResponseDto responseDto = productCustomerService.update(request);
        return new ResponseEntity<>(responseDto, HttpStatus.OK);
    }
}

