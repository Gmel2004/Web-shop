package com.webshop.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Entity
@Table(name = "product_price")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProductPrice {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "product_id", nullable = false)
    private Product product;
    
    @Column(name = "begin_date_time", nullable = false)
    private LocalDateTime beginDateTime;
    
    @Column(name = "end_date_time")
    private LocalDateTime endDateTime;
}
