package com.dansmultipro.TMS.service;

import com.dansmultipro.TMS.dto.CreateResponseDto;
import com.dansmultipro.TMS.dto.UpdateResponseDto;
import com.dansmultipro.TMS.dto.productcustomer.ProductCustomerResponseDto;
import com.dansmultipro.TMS.dto.productcustomer.ProductCustomerUpdateDto;

import java.util.List;

public interface ProductCustomerService {

    List<ProductCustomerResponseDto> getAll();

    CreateResponseDto create(ProductCustomerUpdateDto request);

    UpdateResponseDto update(ProductCustomerUpdateDto request);
}
