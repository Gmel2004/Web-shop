package com.webshop.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "client_card")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ClientCard {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "card_brand_id", nullable = false)
    private CardBrand cardBrand;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "client_id", nullable = false)
    private Client client;
    
    @Column(name = "token", length = 256, nullable = false)
    private String token;
    
    @Column(name = "last_numbers", length = 4, nullable = false)
    private String lastNumbers;
}
