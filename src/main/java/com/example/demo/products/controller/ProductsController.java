package com.example.demo.products.controller;

import com.example.demo.products.dto.ProductsRequest;
import com.example.demo.products.dto.ProductsResponse;
import com.example.demo.products.dto.SellProductsRequest;
import com.example.demo.products.service.ProductsService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductsController {
    private final ProductsService productsService;

    public ProductsController (ProductsService productsService){
        this.productsService = productsService;
    }

    @PostMapping("/create")
    public ResponseEntity<Void> create(@RequestBody ProductsRequest productsRequest){
        productsService.saveProducts(productsRequest);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/find")
    public ResponseEntity<List<ProductsResponse>> getall(){
        return ResponseEntity.ok(productsService.findProductsAll());
    }

    @GetMapping("/find/{id}")
    public ResponseEntity<ProductsResponse> getById(@PathVariable Long id){
        return ResponseEntity.ok(productsService.findProductsById(id));
    }

    @PutMapping("/update{id}")
    public ResponseEntity<Void> update(@PathVariable Long id, @RequestBody ProductsRequest productsRequest){
        productsRequest.setId(id);
        productsService.updateProducts(productsRequest);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/delete/{id}")
    public  ResponseEntity<Void> delete(@PathVariable Long id){
        productsService.deleteProducts(id);
        return ResponseEntity.ok().build();
    }

    @PostMapping("sell")
    public ResponseEntity<Void> sellProducts(@RequestBody SellProductsRequest sellProductsRequest){
        productsService.sellProduct(sellProductsRequest);
        return ResponseEntity.ok().build();
    }

}
