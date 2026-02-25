package com.dansmultipro.TMS.service;

import com.dansmultipro.TMS.dto.CreateResponseDto;
import com.dansmultipro.TMS.dto.UpdateResponseDto;
import com.dansmultipro.TMS.dto.piccustomer.PicCustomerRequestDto;
import com.dansmultipro.TMS.dto.piccustomer.PicCustomerResponseDto;

import java.util.List;

public interface PicCustomerService {

    List<PicCustomerResponseDto> getAll();

    CreateResponseDto create(PicCustomerRequestDto request);

    UpdateResponseDto update(PicCustomerRequestDto request);
}
