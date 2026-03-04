package com.bankapp.service;

import com.bankapp.entity.Account;
import com.bankapp.entity.Transaction;
import com.bankapp.repository.AccountRepository;
import com.bankapp.repository.TransactionRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Service
public class AccountService {

 private final AccountRepository accountRepository;
 private final TransactionRepository transactionRepository;

 public AccountService(AccountRepository accountRepository,
                       TransactionRepository transactionRepository) {
  this.accountRepository = accountRepository;
  this.transactionRepository = transactionRepository;
 }

 @Transactional
 public void transfer(Long fromId, Long toId, BigDecimal amount){

  Account sender = accountRepository.findById(fromId).orElseThrow();
  Account receiver = accountRepository.findById(toId).orElseThrow();

  sender.setBalance(sender.getBalance().subtract(amount));
  receiver.setBalance(receiver.getBalance().add(amount));

  accountRepository.save(sender);
  accountRepository.save(receiver);

  Transaction txn = new Transaction();
  txn.setAmount(amount);
  txn.setTimestamp(LocalDateTime.now());
  txn.setFromAccount(sender);
  txn.setToAccount(receiver);

  transactionRepository.save(txn);
 }
}