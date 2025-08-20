package com.chintan.Search_REST_API.service;

import com.chintan.Search_REST_API.model.Product;


import java.util.List;


public interface ProductService {
    List<Product> searchProducts(String query);

    Product createProduct(Product product);

}
