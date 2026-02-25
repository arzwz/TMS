package com.dansmultipro.TMS.service.impl;

import com.dansmultipro.TMS.constant.Message;
import com.dansmultipro.TMS.dto.CreateResponseDto;
import com.dansmultipro.TMS.dto.DeleteResponseDto;
import com.dansmultipro.TMS.dto.UpdateResponseDto;
import com.dansmultipro.TMS.dto.company.CompanyRequestDto;
import com.dansmultipro.TMS.dto.company.CompanyResponseDto;
import com.dansmultipro.TMS.exception.DataIntegrityException;
import com.dansmultipro.TMS.exception.NotFoundException;
import com.dansmultipro.TMS.model.Company;
import com.dansmultipro.TMS.repository.CompanyRepository;
import com.dansmultipro.TMS.service.CompanyService;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class CompanyServiceImpl extends BaseEntityService implements CompanyService {

    private final CompanyRepository companyRepository;

    public CompanyServiceImpl(CompanyRepository companyRepository) {
        this.companyRepository = companyRepository;
    }

    @Override
    public List<CompanyResponseDto> getAll() {
        return companyRepository.findAll()
                .stream()
                .map(this::toMapper)
                .toList();
    }

    @Override
    public CompanyResponseDto getById(UUID id) {
        Company company = companyRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Company not found"));
        return toMapper(company);
    }

    @Override
    @Transactional(rollbackOn = Exception.class)
    public CreateResponseDto create(CompanyRequestDto request) {
        if (companyRepository.existsByName(request.getName())) {
            throw new DataIntegrityException("Company name already exists");
        }

        Company company = new Company();
        company.setName(request.getName());

        companyRepository.save(create(company));

        return new CreateResponseDto(company.getId(), Message.CREATED.getMsg());
    }

    @Override
    @Transactional(rollbackOn = Exception.class)
    public UpdateResponseDto update(UUID id, CompanyRequestDto request) {
        Company company = companyRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Company not found"));

        if (!company.getName().equals(request.getName())
                && companyRepository.existsByName(request.getName())) {
            throw new DataIntegrityException("Company name already exists");
        }

        company.setName(request.getName());
        companyRepository.save(update(company));

        return new UpdateResponseDto(company.getId(), company.getVersion());
    }

    @Override
    public DeleteResponseDto delete(UUID id) {
        Company company = companyRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Company not found"));
        companyRepository.delete(company);
        return new DeleteResponseDto(Message.DELETED.getMsg());
    }


    private CompanyResponseDto toMapper(Company company) {
        CompanyResponseDto dto = new CompanyResponseDto();
        dto.setId(company.getId());
        dto.setName(company.getName());
        return dto;
    }
}

