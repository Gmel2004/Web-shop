package com.webshop.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "client", uniqueConstraints = {
    @UniqueConstraint(columnNames = "email")
})
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Client {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "name", length = 128, nullable = false)
    private String name;
    
    @Column(name = "email", length = 128, nullable = false, unique = true)
    private String email;
    
    @Column(name = "phone_number", length = 128)
    private String phoneNumber;
    
    @Column(name = "pas_hash", length = 256, nullable = false)
    private String pasHash;
}
