package com.example.demo.products.controller;

import com.example.demo.products.dto.CategoriesRequest;
import com.example.demo.products.dto.CategoriesResponse;
import com.example.demo.products.service.CategoriesService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/category")
public class CategoriesController {
    private final CategoriesService categoriesService;

    public CategoriesController(CategoriesService categoriesService){
        this.categoriesService = categoriesService;
    }

    @PostMapping("/create")
    public ResponseEntity<Void> create(@RequestBody CategoriesRequest categoriesRequest){
        categoriesService.createCategories(categoriesRequest);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/find")
    public ResponseEntity<List<CategoriesResponse>>getAll(){
        return ResponseEntity.ok(categoriesService.findCategoriesAll());
    }

    @GetMapping("/find/{id}")
    public ResponseEntity<CategoriesResponse>getById(@PathVariable Long id){
        return ResponseEntity.ok(categoriesService.findCategoriesById(id));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<Void> update(@PathVariable Long id, @RequestBody CategoriesRequest categoriesRequest){
        categoriesRequest.setId(id);
        categoriesService.updateCategories(categoriesRequest);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id){
        categoriesService.deleteCategories(id);
        return ResponseEntity.ok().build();
    }
}
