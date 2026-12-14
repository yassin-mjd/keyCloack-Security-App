package org.yassine.inventoryservice.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.yassine.inventoryservice.entities.Product;

public interface ProductRepository extends JpaRepository<Product,String> {
}
