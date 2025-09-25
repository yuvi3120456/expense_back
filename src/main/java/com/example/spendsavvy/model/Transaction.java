package com.example.spendsavvy.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.util.Date;
import lombok.Data;

@Data
@Entity
@Table(name = "transactions")
public class Transaction {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private BigDecimal amount;
    private String type;
    private String category;
    private String description;
    @Temporal(TemporalType.DATE)
    private Date date;

    @Column(name = "user_id")
    private Integer userId;
}