package com.dansmultipro.TMS.controller;

import com.dansmultipro.TMS.dto.CreateResponseDto;
import com.dansmultipro.TMS.dto.UpdateResponseDto;
import com.dansmultipro.TMS.dto.piccustomer.PicCustomerRequestDto;
import com.dansmultipro.TMS.dto.piccustomer.PicCustomerResponseDto;
import com.dansmultipro.TMS.service.PicCustomerService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("pic-customers")
public class PicCustomerController {

    private final PicCustomerService picCustomerService;

    public PicCustomerController(PicCustomerService picCustomerService) {
        this.picCustomerService = picCustomerService;
    }

    @GetMapping
    public ResponseEntity<List<PicCustomerResponseDto>> getAll() {
        List<PicCustomerResponseDto> responseDtos = picCustomerService.getAll();
        return new ResponseEntity<>(responseDtos, HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<CreateResponseDto> create(@Valid @RequestBody PicCustomerRequestDto request) {
        CreateResponseDto responseDto = picCustomerService.create(request);
        return new ResponseEntity<>(responseDto, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<UpdateResponseDto> update(@Valid @RequestBody PicCustomerRequestDto request) {
        UpdateResponseDto responseDto = picCustomerService.update(request);
        return new ResponseEntity<>(responseDto, HttpStatus.OK);
    }
}

