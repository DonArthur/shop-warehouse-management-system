package com.example.swms.service;

import com.example.swms.dto.ProductDTO;
import com.example.swms.entity.Product;
import com.example.swms.exception.InsufficientStockException;
import com.example.swms.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ProductService {
    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public ProductDTO create(ProductDTO dto) {
        Product product = new Product();
        product.setName(dto.getName());
        product.setPrice(dto.getPrice());
        product.setQuantity(dto.getQuantity());
        product.setCondition(dto.getCondition());

        Product saved = productRepository.save(product);
        return toDto(saved);
    }

    public List<ProductDTO> findAll() {
        return productRepository.findAll()
                .stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    public ProductDTO findById(Long id) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product Not Found"));
        return toDto(product);
    }

    public ProductDTO update(Long id, ProductDTO dto) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product Not Found"));
        product.setName(dto.getName());
        product.setCondition(dto.getCondition());
        product.setQuantity(dto.getQuantity());
        product.setPrice(dto.getPrice());

        Product updated = productRepository.save(product);
        return toDto(updated);
    }

    public void delete(Long id) {
        if (!productRepository.existsById(id)) {
            throw new RuntimeException("Product Not Found");
        }
        productRepository.deleteById(id);
    }

    public ProductDTO sellStock(Long productId, int amount) {
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new RuntimeException("Product Not Found"));
        if (product.getQuantity() < amount) {
            throw new InsufficientStockException("Insufficient stock");
        }

        product.setQuantity(product.getQuantity() - amount);
        return toDto(productRepository.save(product));
    }

    private ProductDTO toDto(Product product) {
        return new ProductDTO(
                product.getId(),
                product.getName(),
                product.getQuantity(),
                product.getCondition(),
                product.getPrice()
        );
    }
}
