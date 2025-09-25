package com.example.spendsavvy.model;

import jakarta.persistence.*;
import lombok.Data; // Or generate getters/setters manually

@Data
@Entity
@Table(name = "users")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String name;
    @Column(unique = true)
    private String email;
    private String password;
}