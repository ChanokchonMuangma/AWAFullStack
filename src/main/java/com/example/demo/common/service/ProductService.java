package com.example.demo.common.service;

import com.example.demo.common.dto.ProductRequest;
import com.example.demo.common.dto.ProductResponse;
import com.example.demo.common.entity.ProductEntity;
import com.example.demo.common.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ProductService {
    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public void saveProduct(ProductRequest productRequest){
        ProductEntity productEntity = new ProductEntity();
        productEntity.setProduct_code(productRequest.getProduct_code());
        productEntity.setProduct_name(productRequest.getProduct_name());
        productEntity.setPrice(productRequest.getPrice());
        productEntity.setStock(productRequest.getStock());
        productEntity.setStatus(productRequest.getStatus());
        productRepository.save(productEntity);
    }

    public List<ProductResponse> findProductAll(){
        List<ProductResponse> productResponseList = new ArrayList<>();
        List<ProductEntity> productEntities = (List<ProductEntity>) productRepository.findAll();
        for(int i = 0; i < productEntities.size(); i++){
            ProductResponse productResponse = new ProductResponse();
            productResponse.setId(productEntities.get(i).getId());
            productResponse.setProduct_code(productEntities.get(i).getProduct_code());
            productResponse.setProduct_name(productEntities.get(i).getProduct_name());
            productResponse.setPrice(productEntities.get(i).getPrice());
            productResponse.setStock(productEntities.get(i).getStock());
            productResponse.setStatus(productEntities.get(i).getStatus());
            productResponseList.add(productResponse);
        }
        return productResponseList;
    }

    public ProductResponse findProductById(Long id){
        ProductEntity productEntity = productRepository.findById(id).get();
        ProductResponse productResponse = new ProductResponse();
        productResponse.setId(productEntity.getId());
        productResponse.setProduct_code(productEntity.getProduct_code());
        productResponse.setProduct_name(productEntity.getProduct_name());
        productResponse.setPrice(productResponse.getPrice());
        productResponse.setStock(productResponse.getStock());
        productResponse.setStatus(productResponse.getStatus());
        return productResponse;
    }

    public void updateProduct(ProductRequest productRequest){
        ProductEntity productEntity = productRepository.findById(productRequest.getId()).get();
        productEntity.setProduct_code(productRequest.getProduct_code());
        productEntity.setProduct_name(productRequest.getProduct_name());
        productEntity.setPrice(productRequest.getPrice());
        productEntity.setStock(productRequest.getStock());
        productEntity.setStatus(productRequest.getStatus());
        productRepository.save(productEntity);
    }

    public void deleteProduct(Long id){
        productRepository.deleteById(id);
    }
}
