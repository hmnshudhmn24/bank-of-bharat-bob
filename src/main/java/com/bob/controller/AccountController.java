package com.bob.controller;
import org.springframework.web.bind.annotation.*;
import com.bob.service.AccountService;
@RestController
@RequestMapping("/api/accounts")
public class AccountController {
 private final AccountService service;
 public AccountController(AccountService s){this.service=s;}
 @GetMapping("/balance/{acc}")
 public Double balance(@PathVariable String acc){
  return service.getBalance(acc);
 }
}