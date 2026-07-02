package com.webshop.service;

import com.webshop.dto.request.CreateProductRequest;
import com.webshop.dto.request.UpdateProductRequest;
import com.webshop.dto.response.ProductResponse;
import com.webshop.exception.ResourceNotFoundException;
import com.webshop.model.Category;
import com.webshop.model.Product;
import com.webshop.repository.CategoryRepository;
import com.webshop.repository.ProductRepository;
import com.webshop.service.impl.ProductServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProductServiceTest {
    
    @Mock
    private ProductRepository productRepository;
    @Mock
    private CategoryRepository categoryRepository;
    @InjectMocks
    private ProductServiceImpl productService;
    
    private Category category;
    private Product product;
    
    @BeforeEach
    void setUp() {
        category = new Category();
        category.setId(1L);
        category.setName("Electronics");
        
        product = new Product();
        product.setId(1L);
        product.setCategory(category);
        product.setName("Laptop");
        product.setDescription("Gaming laptop");
    }
    
    @Test
    void getAllProducts_ShouldReturnProducts() {
        when(productRepository.findAll(any(PageRequest.class)))
                .thenReturn(new PageImpl<>(List.of(product)));
        
        Page<ProductResponse> result = productService.getAllProducts(PageRequest.of(0, 10));
        
        assertThat(result.getContent()).hasSize(1);
        assertThat(result.getContent().get(0).getName()).isEqualTo("Laptop");
    }
    
    @Test
    void getProductById_WhenExists_ShouldReturnProduct() {
        when(productRepository.findById(1L)).thenReturn(Optional.of(product));
        
        ProductResponse result = productService.getProductById(1L);
        
        assertThat(result.getName()).isEqualTo("Laptop");
    }
    
    @Test
    void getProductById_WhenNotExists_ShouldThrowException() {
        when(productRepository.findById(999L)).thenReturn(Optional.empty());
        
        assertThatThrownBy(() -> productService.getProductById(999L))
                .isInstanceOf(ResourceNotFoundException.class);
    }
    
    @Test
    void createProduct_WhenValid_ShouldCreateProduct() {
        when(categoryRepository.findById(1L)).thenReturn(Optional.of(category));
        when(productRepository.save(any())).thenReturn(product);
        
        CreateProductRequest request = new CreateProductRequest(1L, "Laptop", "Gaming laptop");
        ProductResponse result = productService.createProduct(request);
        
        assertThat(result.getName()).isEqualTo("Laptop");
        verify(productRepository).save(any());
    }
    
    @Test
    void deleteProduct_WhenExists_ShouldDelete() {
        when(productRepository.existsById(1L)).thenReturn(true);
        
        productService.deleteProduct(1L);
        
        verify(productRepository).deleteById(1L);
    }
}
