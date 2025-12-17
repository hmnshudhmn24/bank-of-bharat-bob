package com.bob.service;
import org.springframework.stereotype.Service;
import com.bob.repository.AccountRepository;
@Service
public class AccountService {
 private final AccountRepository repo;
 public AccountService(AccountRepository r){this.repo=r;}
 public Double getBalance(String acc){return repo.findByAccountNumber(acc).getBalance();}
}