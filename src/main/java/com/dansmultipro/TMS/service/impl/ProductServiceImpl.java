package com.dansmultipro.TMS.service.impl;

import com.dansmultipro.TMS.constant.Message;
import com.dansmultipro.TMS.dto.CreateResponseDto;
import com.dansmultipro.TMS.dto.DeleteResponseDto;
import com.dansmultipro.TMS.dto.UpdateResponseDto;
import com.dansmultipro.TMS.dto.product.CreateProductRequestDto;
import com.dansmultipro.TMS.dto.product.ProductResponseDto;
import com.dansmultipro.TMS.dto.product.UpdateProductRequestDto;
import com.dansmultipro.TMS.exception.DataIntegrityException;
import com.dansmultipro.TMS.exception.NotFoundException;
import com.dansmultipro.TMS.model.Product;
import com.dansmultipro.TMS.repository.ProductRepository;
import com.dansmultipro.TMS.service.ProductService;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class ProductServiceImpl extends BaseEntityService implements ProductService {

    private final ProductRepository productRepository;

    @Autowired
    public ProductServiceImpl(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @Override
    public List<ProductResponseDto> getAll() {
        return productRepository.findAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    @Override
    public ProductResponseDto getById(UUID id) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Product not found"));
        return toResponse(product);
    }

    @Override
    @Transactional(rollbackOn = Exception.class)
    public CreateResponseDto create(CreateProductRequestDto request) {

        if (productRepository.existsByCode(request.getCode())) {
            throw new DataIntegrityException("Product code already exists");
        }

        Product product = new Product();
        product.setCode(request.getCode());
        product.setName(request.getName());
        ;

        super.create(product);
        productRepository.save(product);

        return new CreateResponseDto(product.getId(), Message.CREATED.getMsg());
    }

    @Override
    @Transactional(rollbackOn = Exception.class)
    public UpdateResponseDto update(UUID id, UpdateProductRequestDto request) {

        Product product = productRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Product not found"));

        if (!product.getCode().equals(request.getCode())
                && productRepository.existsByCode(request.getCode())) {
            throw new DataIntegrityException("Product code already exists");
        }
        product.setCode(request.getCode());
        product.setName(request.getName());

        super.update(product);
        productRepository.save(product);

        return new UpdateResponseDto(product.getId(), product.getVersion());
    }

    @Override
    public DeleteResponseDto delete(UUID id) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Product not found"));

        productRepository.delete(product);
        return new DeleteResponseDto(Message.DELETED.getMsg());
    }

    private ProductResponseDto toResponse(Product product) {
        ProductResponseDto dto = new ProductResponseDto();
        dto.setId(product.getId());
        dto.setCode(product.getCode());
        dto.setName(product.getName());
        return dto;
    }
}

