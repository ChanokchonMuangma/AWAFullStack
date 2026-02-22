package com.example.demo.products.service;

import com.example.demo.products.dto.CategoriesRequest;
import com.example.demo.products.dto.CategoriesResponse;
import com.example.demo.products.entity.CategoriesEntity;
import com.example.demo.products.repository.CategoriesRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class CategoriesService {
    private final CategoriesRepository categoriesRepository;

    public CategoriesService(CategoriesRepository categoriesRepository) {
        this.categoriesRepository = categoriesRepository;
    }

    public void createCategories(CategoriesRequest categoriesRequest){
        CategoriesEntity categoriesEntity = new CategoriesEntity();
        categoriesEntity.setName(categoriesRequest.getName());
        categoriesEntity.setDescription(categoriesRequest.getDescription());
        categoriesRepository.save(categoriesEntity);
    }

    public List<CategoriesResponse> findCategoriesAll(){
        List<CategoriesResponse> categoriesResponseList = new ArrayList<>();
        List<CategoriesEntity> categoriesEntities = (List<CategoriesEntity>) categoriesRepository.findAll();
        for (int i = 0; i < categoriesEntities.size(); i++){
            CategoriesResponse categoriesResponse = new CategoriesResponse();
            categoriesResponse.setId(categoriesEntities.get(i).getId());
            categoriesResponse.setName(categoriesEntities.get(i).getName());
            categoriesResponse.setDescription(categoriesEntities.get(i).getDescription());
            categoriesResponseList.add(categoriesResponse);
        }
        return categoriesResponseList;
    }

    public CategoriesResponse findCategoriesById(Long id){
        CategoriesEntity categoriesEntity = categoriesRepository.findById(id).get();
        CategoriesResponse categoriesResponse = new CategoriesResponse();
        categoriesResponse.setId(categoriesEntity.getId());
        categoriesResponse.setName(categoriesEntity.getName());
        categoriesResponse.setDescription(categoriesEntity.getDescription());
        return categoriesResponse;
    }

    public void updateCategories(CategoriesRequest categoriesRequest){
        CategoriesEntity categoriesEntity = categoriesRepository.findById(categoriesRequest.getId()).get();
        categoriesEntity.setName(categoriesRequest.getName());
        categoriesEntity.setDescription(categoriesRequest.getDescription());
        categoriesRepository.save(categoriesEntity);
    }

    public void deleteCategories(Long id){
        categoriesRepository.deleteById(id);
    }
}
