package com.dansmultipro.TMS.service.unit;

import com.dansmultipro.TMS.constant.Message;
import com.dansmultipro.TMS.dto.DeleteResponseDto;
import com.dansmultipro.TMS.dto.UpdateResponseDto;
import com.dansmultipro.TMS.dto.company.CompanyRequestDto;
import com.dansmultipro.TMS.dto.company.CompanyResponseDto;
import com.dansmultipro.TMS.model.Company;
import com.dansmultipro.TMS.pojo.AuthorizationPojo;
import com.dansmultipro.TMS.repository.CompanyRepository;
import com.dansmultipro.TMS.service.PrincipalService;
import com.dansmultipro.TMS.service.impl.CompanyServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CompanyService {

    @Mock
    private CompanyRepository companyRepository;
    @Mock
    private PrincipalService principalService;

    @InjectMocks
    private CompanyServiceImpl companyService;

    private Company company1;
    private Company company2;
    private UUID companyId1;
    private UUID companyId2;

    @BeforeEach
    void setup() {
        companyId1 = UUID.randomUUID();
        companyId2 = UUID.randomUUID();

        company1 = new Company();
        company1.setId(companyId1);
        company1.setName("Company A");
        company1.setVersion(1);

        company2 = new Company();
        company2.setId(companyId2);
        company2.setName("Company B");
        company2.setVersion(1);


    }

    @Test
    void shouldReturnAllCompanies() {
        Mockito.when(companyRepository.findAll()).thenReturn(Arrays.asList(company1, company2));

        List<CompanyResponseDto> result = companyService.getAll();

        assertEquals(2, result.size());
        assertEquals("Company A", result.get(0).getName());
        assertEquals("Company B", result.get(1).getName());

        Mockito.verify(companyRepository).findAll();
    }

    @Test
    void shouldReturnCompanyById_whenExists() {
        Mockito.when(companyRepository.findById(companyId1)).thenReturn(Optional.of(company1));

        CompanyResponseDto dto = companyService.getById(companyId1);

        assertNotNull(dto);
        assertEquals(companyId1, dto.getId());
        assertEquals("Company A", dto.getName());

        Mockito.verify(companyRepository).findById(companyId1);
    }


    @Test
    void shouldUpdateCompany_whenValid() {
        companyService.setPrincipalService(principalService);
        Mockito.when(principalService.getPrincipal()).thenReturn(new AuthorizationPojo(UUID.randomUUID().toString()));

        CompanyRequestDto request = new CompanyRequestDto();
        request.setName("Updated Name");

        Mockito.when(companyRepository.findById(companyId1)).thenReturn(Optional.of(company1));
        Mockito.when(companyRepository.existsByName("Updated Name")).thenReturn(false);
        Mockito.when(companyRepository.save(any(Company.class))).thenAnswer(Mockito.any());

        UpdateResponseDto response = companyService.update(companyId1, request);

        assertEquals(companyId1, response.getId());
        assertEquals(company1.getVersion(), response.getVersion());
        assertEquals("Updated Name", company1.getName());

        Mockito.verify(companyRepository).findById(companyId1);
        Mockito.verify(companyRepository).existsByName("Updated Name");
        Mockito.verify(companyRepository).save(any(Company.class));
    }


    @Test
    void shouldDeleteCompany_whenExists() {
        Mockito.when(companyRepository.findById(companyId1)).thenReturn(Optional.of(company1));
        doNothing().when(companyRepository).delete(company1);

        DeleteResponseDto response = companyService.delete(companyId1);

        assertEquals(Message.DELETED.getMsg(), response.getMassage());

        Mockito.verify(companyRepository).findById(companyId1);
        Mockito.verify(companyRepository).delete(company1);
    }

}

