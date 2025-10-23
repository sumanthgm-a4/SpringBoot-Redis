package com.example.redis_gradle_project.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import org.springframework.stereotype.Repository;

import com.example.redis_gradle_project.model.Product;

@Repository
@RepositoryRestResource(path="products")
public interface ProductRepository extends CrudRepository<Product, Long>{

}
