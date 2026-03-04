package com.bankapp.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "transactions")
@Data
public class Transaction {

 @Id
 @GeneratedValue(strategy = GenerationType.IDENTITY)
 private Long id;

 private BigDecimal amount;

 private LocalDateTime timestamp;

 @ManyToOne
 private Account fromAccount;

 @ManyToOne
 private Account toAccount;
}