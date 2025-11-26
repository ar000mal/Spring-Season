package com.example.product_db.Repository;

import org.springframework.data.repository.CrudRepository;
import com.example.product_db.Models.ProductModel;

public interface ProductRepository extends CrudRepository<ProductModel,Integer> {

}