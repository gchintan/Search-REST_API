package com.chintan.Search_REST_API.service.impl;

import com.chintan.Search_REST_API.model.Product;
import com.chintan.Search_REST_API.repository.ProductRepository;
import com.chintan.Search_REST_API.service.ProductService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductServiceImpl implements ProductService {

    private ProductRepository productRepository;

    public ProductServiceImpl(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @Override
    public List<Product> searchProducts(String query) {
       List<Product> product = productRepository.searchProducts(query);
        return product;
    }

    @Override
    public Product createProduct(Product product) {
        return productRepository.save(product);
    }
}
