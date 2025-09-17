package com.schoolsoft.demo.service;

import com.schoolsoft.demo.dto.CategoryDto;
import com.schoolsoft.demo.entity.CategoryEntity;
import com.schoolsoft.demo.repository.CategoryRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CategoryServiceTest {

    @Mock
    private CategoryRepository categoryRepository;

    @InjectMocks
    private CategoryService categoryService;

    @Test
    void testGetAllCategories() {
        List<CategoryEntity> mockCategories = Arrays.asList(
                new CategoryEntity("教學資源", "Teaching Resources", "TR001"),
                new CategoryEntity("學習活動", "Learning Activities", "LA001")
        );
        mockCategories.get(0).setId(1L);
        mockCategories.get(1).setId(2L);

        when(categoryRepository.findAll()).thenReturn(mockCategories);

        List<CategoryDto> result = categoryService.getAllCategories();

        assertNotNull(result);
        assertEquals(2, result.size());
        assertEquals("教學資源", result.get(0).getChineseName());
    }

    @Test
    void testCreateCategory() {
        CategoryDto inputDto = new CategoryDto(null, "新類別", "New Category", "NC001");
        CategoryEntity savedEntity = new CategoryEntity("新類別", "New Category", "NC001");
        savedEntity.setId(1L);

        when(categoryRepository.save(any(CategoryEntity.class))).thenReturn(savedEntity);

        CategoryDto result = categoryService.createCategory(inputDto);

        assertNotNull(result);
        assertEquals(1L, result.getId());
        assertEquals("新類別", result.getChineseName());
    }

    @Test
    void testUpdateCategory() {
        CategoryEntity existingEntity = new CategoryEntity("舊類別", "Old Category", "OC001");
        existingEntity.setId(1L);

        CategoryDto updateDto = new CategoryDto(1L, "新類別", "New Category", "NC001");

        when(categoryRepository.findById(1L)).thenReturn(Optional.of(existingEntity));
        when(categoryRepository.save(any(CategoryEntity.class))).thenReturn(existingEntity);

        CategoryDto result = categoryService.updateCategory(1L, updateDto);

        assertNotNull(result);
        assertEquals("新類別", result.getChineseName());
        verify(categoryRepository).save(existingEntity);
    }

    @Test
    void testDeleteCategory() {
        when(categoryRepository.existsById(1L)).thenReturn(true);

        categoryService.deleteCategory(1L);

        verify(categoryRepository).deleteById(1L);
    }

    @Test
    void testDeleteCategoryNotFound() {
        when(categoryRepository.existsById(1L)).thenReturn(false);

        assertThrows(RuntimeException.class, () -> categoryService.deleteCategory(1L));
    }
}