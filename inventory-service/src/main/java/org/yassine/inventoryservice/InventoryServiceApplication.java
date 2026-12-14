package org.yassine.inventoryservice;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.yassine.inventoryservice.entities.Product;
import org.yassine.inventoryservice.repositories.ProductRepository;

import java.util.UUID;

@SpringBootApplication
public class InventoryServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(InventoryServiceApplication.class, args);
    }
    @Bean
    CommandLineRunner commandLineRunner(ProductRepository productRepository){
        return args -> {
            productRepository.save(Product.builder().id(UUID.randomUUID().toString()).name("computer").price(2300).quantity(122).build());
            productRepository.save(Product.builder().id(UUID.randomUUID().toString()).name("samsung").price(2000).quantity(500).build());
            productRepository.save(Product.builder().id(UUID.randomUUID().toString()).name("iphone").price(6000).quantity(13).build());
        };
    }
}
