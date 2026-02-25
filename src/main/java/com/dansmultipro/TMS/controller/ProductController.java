package com.dansmultipro.TMS.controller;

import com.dansmultipro.TMS.dto.CreateResponseDto;
import com.dansmultipro.TMS.dto.DeleteResponseDto;
import com.dansmultipro.TMS.dto.UpdateResponseDto;
import com.dansmultipro.TMS.dto.product.CreateProductRequestDto;
import com.dansmultipro.TMS.dto.product.ProductResponseDto;
import com.dansmultipro.TMS.dto.product.UpdateProductRequestDto;
import com.dansmultipro.TMS.service.ProductService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("products")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping
    public ResponseEntity<List<ProductResponseDto>> getAll() {
        List<ProductResponseDto> responseDtos = productService.getAll();
        return new ResponseEntity<>(responseDtos, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductResponseDto> getById(@PathVariable UUID id) {
        ProductResponseDto responseDto = productService.getById(id);
        return new ResponseEntity<>(responseDto, HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<CreateResponseDto> create(@Valid @RequestBody CreateProductRequestDto request) {
        CreateResponseDto responseDto = productService.create(request);
        return new ResponseEntity<>(responseDto, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<UpdateResponseDto> update(@PathVariable UUID id, @Valid @RequestBody UpdateProductRequestDto request) {
        UpdateResponseDto responseDto = productService.update(id, request);
        return new ResponseEntity<>(responseDto, HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<DeleteResponseDto> delete(@PathVariable UUID id) {
        DeleteResponseDto responseDto = productService.delete(id);
        return new ResponseEntity<>(responseDto, HttpStatus.OK);
    }
}

