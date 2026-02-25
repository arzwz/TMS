package com.dansmultipro.TMS.service.impl;

import com.dansmultipro.TMS.constant.Message;
import com.dansmultipro.TMS.dto.CreateResponseDto;
import com.dansmultipro.TMS.dto.UpdateResponseDto;
import com.dansmultipro.TMS.dto.productcustomer.ProductCustomerResponseDto;
import com.dansmultipro.TMS.dto.productcustomer.ProductCustomerUpdateDto;
import com.dansmultipro.TMS.exception.DataMismatchException;
import com.dansmultipro.TMS.exception.NotFoundException;
import com.dansmultipro.TMS.model.Product;
import com.dansmultipro.TMS.model.ProductCustomer;
import com.dansmultipro.TMS.model.User;
import com.dansmultipro.TMS.repository.ProductCustomerRepository;
import com.dansmultipro.TMS.repository.ProductRepository;
import com.dansmultipro.TMS.repository.UserRepository;
import com.dansmultipro.TMS.service.ProductCustomerService;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class ProductCustomerServiceImpl extends BaseEntityService implements ProductCustomerService {

    private final ProductCustomerRepository repository;
    private final ProductRepository productRepository;
    private final UserRepository userRepository;

    public ProductCustomerServiceImpl(ProductCustomerRepository repository,
                                      ProductRepository productRepository,
                                      UserRepository userRepository) {
        this.repository = repository;
        this.productRepository = productRepository;
        this.userRepository = userRepository;
    }

    @Override
    public List<ProductCustomerResponseDto> getAll() {
        return repository.findAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    @Override
    @Transactional(rollbackOn = Exception.class)
    public CreateResponseDto create(ProductCustomerUpdateDto request) {
        User customer = userRepository.findById(request.getCustomerId())
                .orElseThrow(() -> new NotFoundException("Customer not Found"));

        if (!"CUST".equals(customer.getRole().getCode())) {
            throw new DataMismatchException("User is not a customer");
        }


        List<Product> products = productRepository.findAllById(request.getProductId());
        if (products.size() != request.getProductId().size()) {
            throw new NotFoundException("Product Not Found");
        }

        for (Product product : products) {
            boolean exists = repository.existsByProductIdAndCustomerId(product.getId(), customer.getId());
            if (exists) {
                continue;
            }
            ProductCustomer pc = new ProductCustomer();
            pc.setCustomer(customer);
            pc.setProduct(product);

            repository.save(pc);
        }
        return new CreateResponseDto(Message.CREATED.getMsg());

    }

    @Override
    @Transactional(rollbackOn = Exception.class)
    public UpdateResponseDto update(ProductCustomerUpdateDto request) {
        User customer = userRepository.findById(request.getCustomerId()).orElseThrow(() -> new NotFoundException("Customer not found"));

        List<Product> products = productRepository.findAllById(request.getProductId());
        if (products.size() != request.getProductId().size()) {
            throw new NotFoundException("One or more products not found");
        }
        List<ProductCustomer> existingRelations = repository.findAllById(request.getProductId());

        Set<UUID> existingProductIds = existingRelations.stream()
                .map(pc -> pc.getProduct().getId())
                .collect(Collectors.toSet());

        Set<UUID> newProductIds = new HashSet<>(request.getProductId());

        List<UUID> productIdsToDelete = existingProductIds.stream()
                .filter(id -> !newProductIds.contains(id))
                .toList();

        if (!productIdsToDelete.isEmpty()) {
            repository.deleteAllByCustomerIdAndProductIdIn(customer.getId(), productIdsToDelete);
        }

        for (Product product : products) {
            if (!existingProductIds.contains(product.getId())) {
                ProductCustomer pc = new ProductCustomer();
                pc.setProduct(product);
                pc.setCustomer(customer);

                create(pc);
                repository.save(pc);
            }

        }
        return new UpdateResponseDto(Message.UPDATED.getMsg());
    }


    private ProductCustomerResponseDto toResponse(ProductCustomer entity) {
        ProductCustomerResponseDto dto = new ProductCustomerResponseDto();
        dto.setId(entity.getId());
        dto.setProductCode(entity.getProduct().getCode());
        dto.setProductName(entity.getProduct().getName());
        dto.setCustomerId(entity.getCustomer().getId());
        dto.setCustomerName(entity.getCustomer().getFullName());
        return dto;
    }
}

