package com.ecommerce.ProductService.repository;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.ecommerce.ProductService.document.Category;

public interface CategoryRepository extends MongoRepository<Category,String>{

}
