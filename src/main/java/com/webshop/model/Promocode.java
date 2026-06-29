package com.webshop.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Entity
@Table(name = "promocode", uniqueConstraints = {
    @UniqueConstraint(columnNames = "code")
})
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Promocode {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "rule_id")
    private Rule rule;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "product_id")
    private Product product;
    
    @Column(name = "code", length = 128, nullable = false, unique = true)
    private String code;
    
    @Column(name = "percent", nullable = false)
    private Integer percent;
    
    @Column(name = "begin_date_time", nullable = false)
    private LocalDateTime beginDateTime;
    
    @Column(name = "end_date_time")
    private LocalDateTime endDateTime;
}
