package com.ecommerce.ProductService.repository;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.ecommerce.ProductService.document.product;

public interface ProductRepository extends MongoRepository<product,String> {

}
