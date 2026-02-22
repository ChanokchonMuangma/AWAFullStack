package com.example.demo.products.service;

import com.example.demo.products.dto.ProductsRequest;
import com.example.demo.products.dto.ProductsResponse;
import com.example.demo.products.dto.SellProductsRequest;
import com.example.demo.products.entity.ProductsEntity;
import com.example.demo.products.repository.ProductsRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Service
public class ProductsService {
    private final ProductsRepository productsRepository;

    public ProductsService(ProductsRepository productsRepository){
        this.productsRepository = productsRepository;
    }

    public void saveProducts(ProductsRequest productsRequest){
        ProductsEntity productsEntity = new ProductsEntity();
        productsEntity.setCategoryId(productsRequest.getCategoryId());
        productsEntity.setName(productsRequest.getName());
        productsEntity.setDescription(productsRequest.getDescription());
        productsEntity.setPrice(productsRequest.getPrice());
        productsEntity.setStock(productsRequest.getStock());
        productsRepository.save(productsEntity);
    }

    public List<ProductsResponse> findProductsAll() {
        List<ProductsResponse> productsResponseList = new ArrayList<>();
        List<ProductsEntity> productsEntities = (List<ProductsEntity>) productsRepository.findAll();
        for (int i = 0; i < productsEntities.size(); i++){
            ProductsResponse productsResponse = new ProductsResponse();
            productsResponse.setId(productsEntities.get(i).getId());
            productsResponse.setCategoryId(productsEntities.get(i).getCategoryId());
            productsResponse.setName(productsEntities.get(i).getName());
            productsResponse.setDescription(productsEntities.get(i).getDescription());
            productsResponse.setPrice(productsEntities.get(i).getPrice());
            productsResponse.setStock(productsEntities.get(i).getStock());
            productsResponseList.add(productsResponse);
        }
        return productsResponseList;
    }

    public ProductsResponse findProductsById(Long id){
        ProductsEntity productsEntity = productsRepository.findById(id).get();
        ProductsResponse productsResponse = new ProductsResponse();
        productsResponse.setId(productsEntity.getId());
        productsResponse.setCategoryId(productsEntity.getCategoryId());
        productsResponse.setName(productsEntity.getName());
        productsResponse.setDescription(productsEntity.getDescription());
        productsResponse.setPrice(productsEntity.getPrice());
        productsResponse.setStock(productsEntity.getStock());
        return productsResponse;
    }

    public void updateProducts(ProductsRequest productsRequest){
        ProductsEntity productsEntity = productsRepository.findById(productsRequest.getId()).get();
        productsEntity.setCategoryId(productsRequest.getCategoryId());
        productsEntity.setName(productsRequest.getName());
        productsEntity.setDescription(productsRequest.getDescription());
        productsEntity.setPrice(productsRequest.getPrice());
        productsEntity.setStock(productsRequest.getStock());
        productsRepository.save(productsEntity);
    }

    public void deleteProducts(Long id){
        productsRepository.deleteById(id);
    }

    public void sellProduct(SellProductsRequest sellProductsRequest){
        ProductsEntity productsEntity = productsRepository.findById(sellProductsRequest.getProductsId()).orElse(null);
        if (productsEntity == null){
            System.out.println("ไม่พบสินค้าในระบบ");
            return;
        } if (productsEntity.getStock() <= 0) {
            System.out.println("สินค้าหมด");
            return;
        } if (sellProductsRequest.getMoney().compareTo(BigDecimal.ZERO) <= 0) {
            System.out.println("จำนวนเงินไม่ถูกต้อง");
            return;
        } if (sellProductsRequest.getCountProducts() <= 0){
            System.out.println("จำนวนซื้อสินค้าต้องมากกว่า 0");
            return;
        } if (sellProductsRequest.getCountProducts() > productsEntity.getStock()){
            System.out.println("จำนวนเงินไม่เพียงพอ");
            return;
        }
        BigDecimal totalPrice = productsEntity.getPrice().multiply(new BigDecimal(sellProductsRequest.getCountProducts()));
        if (sellProductsRequest.getMoney().compareTo(totalPrice) < 0){
            System.out.println("จำนวนเงินไม่เพียงพอ");
            return;
        }
        Integer newStock = productsEntity.getStock() - sellProductsRequest.getCountProducts();
        productsEntity.setStock(newStock);
        productsRepository.save(productsEntity);
        System.out.println("สั่งซื้อสำเร็จ ยอดสั่งซื้อรวม ");
    }
}
