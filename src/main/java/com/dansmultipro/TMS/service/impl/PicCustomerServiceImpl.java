package com.dansmultipro.TMS.service.impl;


import com.dansmultipro.TMS.constant.Message;
import com.dansmultipro.TMS.constant.RoleEnum;
import com.dansmultipro.TMS.dto.CreateResponseDto;
import com.dansmultipro.TMS.dto.UpdateResponseDto;
import com.dansmultipro.TMS.dto.piccustomer.CustomerResponseDTo;
import com.dansmultipro.TMS.dto.piccustomer.PicCustomerRequestDto;
import com.dansmultipro.TMS.dto.piccustomer.PicCustomerResponseDto;
import com.dansmultipro.TMS.exception.DataMismatchException;
import com.dansmultipro.TMS.exception.NotFoundException;
import com.dansmultipro.TMS.model.PicCustomer;
import com.dansmultipro.TMS.model.User;
import com.dansmultipro.TMS.repository.PicCustomerRepository;
import com.dansmultipro.TMS.repository.UserRepository;
import com.dansmultipro.TMS.service.PicCustomerService;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class PicCustomerServiceImpl extends BaseEntityService implements PicCustomerService {

    private final PicCustomerRepository repository;
    private final UserRepository userRepository;

    public PicCustomerServiceImpl(PicCustomerRepository repository,
                                  UserRepository userRepository) {
        this.repository = repository;
        this.userRepository = userRepository;
    }

    @Override
    public List<PicCustomerResponseDto> getAll() {

        List<PicCustomer> list = repository.findAll();

        Map<UUID, PicCustomerResponseDto> result = new HashMap<>();

        for (PicCustomer pc : list) {
            User pic = pc.getPic();
            User customer = pc.getCustomer();

            PicCustomerResponseDto dto = result.get(pic.getId());
            if (dto == null) {
                dto = new PicCustomerResponseDto();
                dto.setPicId(pic.getId());
                dto.setPicName(pic.getFullName());
                dto.setCustomerResponses(new ArrayList<>());
                result.put(pic.getId(), dto);
            }

            CustomerResponseDTo c = new CustomerResponseDTo();
            c.setCustomerId(customer.getId());
            c.setCustomerName(customer.getFullName());

            dto.getCustomerResponses().add(c);
        }

        return new ArrayList<>(result.values());
    }

    @Override
    @Transactional(rollbackOn = Exception.class)
    public CreateResponseDto create(PicCustomerRequestDto request) {

        User pic = userRepository.findById(request.getPicId())
                .orElseThrow(() -> new NotFoundException("PIC Not Found"));
        if (!RoleEnum.PIC.getDesc().equalsIgnoreCase(pic.getRole().getCode())) {
            throw new DataMismatchException("User is not a pic");
        }

        List<User> customers = userRepository.findAllById(request.getCustomerId());

        if (customers.size() != request.getCustomerId().size()) {
            throw new NotFoundException("Customer Not Found");
        }

        for (User customer : customers) {
            if (!RoleEnum.CUST.getDesc().equalsIgnoreCase(customer.getRole().getCode())) {
                throw new DataMismatchException("User is not a Customer");
            }
            boolean exists = repository.existsByPicIdAndCustomerId(pic.getId(), customer.getId());

            if (exists) {
                continue;
            }

            PicCustomer pc = new PicCustomer();
            pc.setPic(pic);
            pc.setCustomer(customer);

            repository.save(create(pc));
        }

        return new CreateResponseDto(Message.CREATED.getMsg());
    }

    @Override
    @Transactional(rollbackOn = Exception.class)
    public UpdateResponseDto update(PicCustomerRequestDto request) {

        User pic = userRepository.findById(request.getPicId())
                .orElseThrow(() -> new NotFoundException("PIC Not Found"));

        List<User> customers = userRepository.findAllById(request.getCustomerId());
        if (customers.size() != request.getCustomerId().size()) {
            throw new NotFoundException("Customer Not Found");
        }
        List<PicCustomer> existingRelations = repository.findAllById(request.getCustomerId());
        Set<UUID> existingCustomerIds = existingRelations.stream()
                .map(pc -> pc.getCustomer().getId())
                .collect(Collectors.toSet());

        Set<UUID> newCustomerIds = new HashSet<>(request.getCustomerId());

        List<UUID> customerIdsToDeleted = existingCustomerIds.stream()
                .filter(id -> !newCustomerIds.contains(id))
                .toList();

        if (!customerIdsToDeleted.isEmpty()) {
            repository.deleteAllByPicIdAndCustomerIdIn(pic.getId(), customerIdsToDeleted);
        }
        for (User customer : customers) {
            if (!existingCustomerIds.contains(customer.getId())) {
                PicCustomer pc = new PicCustomer();
                pc.setPic(pic);
                pc.setCustomer(customer);

                repository.save(create(pc));
            }
        }
        return new UpdateResponseDto(Message.UPDATED.getMsg());
    }

}

