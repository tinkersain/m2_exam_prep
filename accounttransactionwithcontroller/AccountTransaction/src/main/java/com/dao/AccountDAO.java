package com.dao;

import java.time.LocalDate;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.bean.Account;
import com.bean.Transactions;
import com.repository.AccountRepository;
import com.repository.TransactionsRepository;

@Repository
public class AccountDAO {

	@Autowired
	private AccountRepository accountRepository;

	@Autowired
	private TransactionsRepository transactionsRepository;

	public Account addAccount(Account account) {
		return accountRepository.save(account);
	}

	public Transactions performTransactionOnAccount(int accountNumber, Transactions transaction)
	{
		Account account = accountRepository.findById(accountNumber).orElseThrow();
		transaction.setAccount(account);
		return transactionsRepository.save(transaction);
	}

    public List<Transactions> retrieveTransactionDetails(int accountNumber, LocalDate startDate, LocalDate endDate)
	{
		return transactionsRepository.findByAccountAccountNumberAndTransactionDateBetween(accountNumber, startDate, endDate);
	}

}
