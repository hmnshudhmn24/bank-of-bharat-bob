package com.bob.service;
import org.springframework.stereotype.Service;
import com.bob.repository.*;
import com.bob.model.*;
import java.time.LocalDateTime;
@Service
public class TransactionService {
 private final AccountRepository accRepo;
 private final TransactionRepository txRepo;
 public TransactionService(AccountRepository a,TransactionRepository t){accRepo=a;txRepo=t;}
 public void transfer(String from,String to,Double amt){
  Account a=accRepo.findByAccountNumber(from);
  Account b=accRepo.findByAccountNumber(to);
  a.setBalance(a.getBalance()-amt);
  b.setBalance(b.getBalance()+amt);
  accRepo.save(a); accRepo.save(b);
  Transaction tx=new Transaction();
  tx.setFromAccount(from); tx.setToAccount(to);
  tx.setAmount(amt); tx.setTimestamp(LocalDateTime.now());
  txRepo.save(tx);
 }
}