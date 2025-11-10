package com.example.ecommerce.service;

import com.example.ecommerce.entity.Product;
import com.example.ecommerce.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class Ecommerce {
    @Autowired
    private ProductRepository  repo;

    public List<Product> getAllProducts(){
        return repo.findAll();
    }

    public Product saveProduct(Product product){
        return repo.save(product);
    }
    public void deleteproduct(Long id){
         repo.deleteById(id);
    }
}
