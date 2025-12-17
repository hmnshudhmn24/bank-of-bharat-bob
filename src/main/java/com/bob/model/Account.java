package com.bob.model;
import jakarta.persistence.*;
@Entity
public class Account {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
 private Long id;
 private String accountNumber;
 private Double balance;
 @ManyToOne private User user;
 public String getAccountNumber(){return accountNumber;}
 public Double getBalance(){return balance;}
 public void setBalance(Double b){this.balance=b;}
}