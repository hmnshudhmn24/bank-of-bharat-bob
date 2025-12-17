package com.bob.model;
import jakarta.persistence.*;
import java.time.LocalDateTime;
@Entity
public class Transaction {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
 private Long id;
 private String fromAccount;
 private String toAccount;
 private Double amount;
 private LocalDateTime timestamp;
 public void setFromAccount(String v){fromAccount=v;}
 public void setToAccount(String v){toAccount=v;}
 public void setAmount(Double v){amount=v;}
 public void setTimestamp(LocalDateTime t){timestamp=t;}
}