package com.back.test.service;

import com.back.test.dto.ProductDto;
import com.back.test.entities.Product;
import com.back.test.repository.ProductRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class ProductService {

    private ProductRepository productRepository;

    public List<ProductDto> getAllProduct() {
        return productRepository.findAll()
        		.stream()
        		.map(Product::getDto)
        		.collect(Collectors.toList());
    }

    public ProductDto addProduct(Product product) {
        return productRepository.save(product).getDto();
    }

    public ProductDto getById(Long id) {
        return productRepository.findById(id).orElse(null).getDto();
    }
}
