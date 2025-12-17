package com.bob.controller;
import org.springframework.web.bind.annotation.*;
import com.bob.service.TransactionService;
@RestController
@RequestMapping("/api/transactions")
public class TransactionController {
 private final TransactionService service;
 public TransactionController(TransactionService s){this.service=s;}
 @PostMapping("/transfer")
 public String transfer(@RequestParam String from,@RequestParam String to,@RequestParam Double amount){
  service.transfer(from,to,amount);
  return "Transfer Successful";
 }
}