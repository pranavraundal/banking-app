package com.bankapp.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.math.BigDecimal;

@Entity
@Data
public class Account {

 @Id
 @GeneratedValue(strategy = GenerationType.IDENTITY)
 private Long id;

 private String accountNumber;

 private String type;

 private BigDecimal balance;

 @ManyToOne
 private User user;
}