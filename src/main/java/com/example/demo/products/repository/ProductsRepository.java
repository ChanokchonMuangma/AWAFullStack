package com.example.demo.products.repository;

import com.example.demo.products.entity.ProductsEntity;
import org.springframework.data.repository.CrudRepository;

public interface ProductsRepository extends CrudRepository<ProductsEntity, Long> {
}
