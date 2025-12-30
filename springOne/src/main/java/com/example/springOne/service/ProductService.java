package com.example.springOne.service;


import com.example.springOne.model.Product;
import com.example.springOne.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Service
public class ProductService {

    @Autowired
    ProductRepository repo;


    public List<Product> getProducts() {
        return repo.findAll();
    }


    public Product getProductById(int prodId) {
        return repo.findById(prodId).orElse(null);
    }

    public boolean addProduct(Product product) {
        repo.save(product);
        return true;
    }

    public Product updateProduct(Product product) {
        repo.save(product);
        return product;
    }

    public boolean deleteProduct(int prodId) {
        repo.deleteById(prodId);
        return true;
    }


//    public Product getProductById(int prodId) {
//        return data.stream().filter(p -> p.getProdId() == prodId).findFirst().get();
//    }
}
