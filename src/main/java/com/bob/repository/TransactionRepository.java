package com.bob.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.bob.model.Transaction;
public interface TransactionRepository extends JpaRepository<Transaction,Long> {}