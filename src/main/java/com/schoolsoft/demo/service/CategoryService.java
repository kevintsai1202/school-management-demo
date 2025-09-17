package com.schoolsoft.demo.service;

import com.schoolsoft.demo.dto.CategoryDto;
import com.schoolsoft.demo.entity.CategoryEntity;
import com.schoolsoft.demo.repository.CategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CategoryService {

    @Autowired
    private CategoryRepository categoryRepository;

    public List<CategoryDto> getAllCategories() {
        List<CategoryEntity> categories = categoryRepository.findAll();
        return categories.stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    public CategoryDto createCategory(CategoryDto categoryDto) {
        CategoryEntity entity = new CategoryEntity(
                categoryDto.getChineseName(),
                categoryDto.getEnglishName(),
                categoryDto.getGroupCode()
        );
        CategoryEntity saved = categoryRepository.save(entity);
        return convertToDto(saved);
    }

    public CategoryDto updateCategory(Long id, CategoryDto categoryDto) {
        CategoryEntity entity = categoryRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Category not found with id: " + id));

        entity.setChineseName(categoryDto.getChineseName());
        entity.setEnglishName(categoryDto.getEnglishName());
        entity.setGroupCode(categoryDto.getGroupCode());

        CategoryEntity updated = categoryRepository.save(entity);
        return convertToDto(updated);
    }

    public void deleteCategory(Long id) {
        if (!categoryRepository.existsById(id)) {
            throw new RuntimeException("Category not found with id: " + id);
        }
        categoryRepository.deleteById(id);
    }

    private CategoryDto convertToDto(CategoryEntity entity) {
        return new CategoryDto(
                entity.getId(),
                entity.getChineseName(),
                entity.getEnglishName(),
                entity.getGroupCode()
        );
    }
}