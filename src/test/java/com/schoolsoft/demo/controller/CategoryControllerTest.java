package com.schoolsoft.demo.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.schoolsoft.demo.dto.CategoryDto;
import com.schoolsoft.demo.service.CategoryService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Arrays;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(CategoryController.class)
class CategoryControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private CategoryService categoryService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void testGetAllCategories() throws Exception {
        List<CategoryDto> categories = Arrays.asList(
                new CategoryDto(1L, "教學資源", "Teaching Resources", "TR001"),
                new CategoryDto(2L, "學習活動", "Learning Activities", "LA001")
        );

        when(categoryService.getAllCategories()).thenReturn(categories);

        mockMvc.perform(get("/api/v4/categories"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$").isArray())
                .andExpect(jsonPath("$.length()").value(2))
                .andExpect(jsonPath("$[0].id").value(1))
                .andExpect(jsonPath("$[0].chineseName").value("教學資源"));
    }

    @Test
    void testCreateCategory() throws Exception {
        CategoryDto inputDto = new CategoryDto(null, "新類別", "New Category", "NC001");
        CategoryDto savedDto = new CategoryDto(1L, "新類別", "New Category", "NC001");

        when(categoryService.createCategory(any(CategoryDto.class))).thenReturn(savedDto);

        mockMvc.perform(post("/api/v4/categories")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(inputDto)))
                .andExpect(status().isCreated())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.chineseName").value("新類別"));
    }

    @Test
    void testUpdateCategory() throws Exception {
        CategoryDto updateDto = new CategoryDto(1L, "更新類別", "Updated Category", "UC001");

        when(categoryService.updateCategory(eq(1L), any(CategoryDto.class))).thenReturn(updateDto);

        mockMvc.perform(put("/api/v4/categories/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(updateDto)))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.chineseName").value("更新類別"));
    }

    @Test
    void testDeleteCategory() throws Exception {
        mockMvc.perform(delete("/api/v4/categories/1"))
                .andExpect(status().isNoContent());
    }
}