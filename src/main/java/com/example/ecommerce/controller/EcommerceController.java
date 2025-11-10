package com.example.ecommerce.controller;

import com.example.ecommerce.entity.Product;
import com.example.ecommerce.service.Ecommerce;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/ecommerce")
public class EcommerceController {
    @Autowired
    private Ecommerce ecommerce;

    @GetMapping
    public List<Product> getAll(){
        return ecommerce.getAllProducts();
    }
    @PostMapping
    public Product create(@RequestBody Product product){
        return ecommerce.saveProduct(product);
    }
    @DeleteMapping("/id")
    public void delete(@PathVariable Long id){
         ecommerce.deleteproduct(id);
    }

//    @PatchMapping
//    public ResponseEntity<Product>  update(@PathVariable Long id,@RequestBody ){
//        return ecommerce.saveProduct();
//    }

}
