package com.dansmultipro.TMS.service;

import com.dansmultipro.TMS.dto.CreateResponseDto;
import com.dansmultipro.TMS.dto.DeleteResponseDto;
import com.dansmultipro.TMS.dto.UpdateResponseDto;
import com.dansmultipro.TMS.dto.product.CreateProductRequestDto;
import com.dansmultipro.TMS.dto.product.ProductResponseDto;
import com.dansmultipro.TMS.dto.product.UpdateProductRequestDto;

import java.util.List;
import java.util.UUID;

public interface ProductService {

    List<ProductResponseDto> getAll();

    ProductResponseDto getById(UUID id);

    CreateResponseDto create(CreateProductRequestDto request);

    UpdateResponseDto update(UUID id, UpdateProductRequestDto request);

    DeleteResponseDto delete(UUID id);
}

