package com.example.springOne.controller;

import com.example.springOne.model.Product;
import com.example.springOne.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
public class ProductController {

    @Autowired
    ProductService productService;

    @RequestMapping("/products")
    public List<Product> returnProducts() {
        return productService.getProducts();
    }


    @RequestMapping("/getProductById/{prodId}")
    public Product getProductById(@PathVariable int prodId) {
        return productService.getProductById(prodId);
    }

    @PostMapping("/addProduct")
    public String addProduct(@RequestBody Product product) {
        if (productService.addProduct(product)) {
            return "Product Added";
        } else {
            return "Error adding Product";
        }
    }

    @PutMapping("/updateProduct")
    public Product updateProduct(@RequestBody Product product){
        System.out.println(product);
        return productService.updateProduct(product);
    }

    @DeleteMapping("/deleteProduct/{prodId}")
    public String deleteProduct(@PathVariable int prodId){
        if (productService.deleteProduct(prodId)){
            return "Deleted";
        }
        return "No such product present";
    }

}
