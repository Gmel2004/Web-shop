package com.webshop.dto.request;

import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class UpdateProductRequest {
    
    private Long categoryId;
    
    @Size(max = 128, message = "Product name must not exceed 128 characters")
    private String name;
    
    @Size(max = 512, message = "Description must not exceed 512 characters")
    private String description;
}
