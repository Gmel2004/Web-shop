package com.webshop.service;

import com.webshop.dto.request.CreateCategoryRequest;
import com.webshop.dto.response.CategoryResponse;

import java.util.List;

public interface CategoryService {
    List<CategoryResponse> getAllCategories();
    CategoryResponse getCategoryById(Long id);
    CategoryResponse createCategory(CreateCategoryRequest request);
    void deleteCategory(Long id);
}
