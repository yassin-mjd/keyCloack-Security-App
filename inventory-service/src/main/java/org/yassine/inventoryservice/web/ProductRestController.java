package org.yassine.inventoryservice.web;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.yassine.inventoryservice.entities.Product;
import org.yassine.inventoryservice.repositories.ProductRepository;

import java.util.List;

@RestController
@RequestMapping
public class ProductRestController {
    private ProductRepository productRepository;

    public ProductRestController(ProductRepository productRepository){
        this.productRepository=productRepository;

    }
    @GetMapping("/api/products")
    public List<Product> productList(){
        return productRepository.findAll();
    }
    @GetMapping("/api/products/{id}")
    public Product productById(@PathVariable String id){
        return productRepository.findById(id).get();
    }
}
