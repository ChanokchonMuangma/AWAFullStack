package com.example.demo.common.controller;

import com.example.demo.common.dto.ProductRequest;
import com.example.demo.common.dto.ProductResponse;
import com.example.demo.common.service.ProductService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/product")
public class ProductController {
    private final ProductService productService;

    public ProductController(ProductService productService){
        this.productService = productService;
    }

    @PostMapping("/create")
    public ResponseEntity<Void> create(@RequestBody ProductRequest productRequest){
        productService.saveProduct(productRequest);
        return  ResponseEntity.ok().build();
    }

    @GetMapping("/get-all")
    public ResponseEntity<List<ProductResponse>> getAll(){
        List<ProductResponse> productResponseList = productService.findProductAll();
        return ResponseEntity.ok(productResponseList);
    }

    @GetMapping("/get-by-id/{id}")
    public ResponseEntity<ProductResponse> getByID(@PathVariable Long id){
        ProductResponse productResponse = productService.findProductById(id);
        return ResponseEntity.ok(productResponse);
    }

    @PutMapping("/update")
    public ResponseEntity<Void> update(@RequestBody ProductRequest productRequest){
        productService.updateProduct(productRequest);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id){
        productService.deleteProduct(id);
        return ResponseEntity.ok().build();
    }
}
