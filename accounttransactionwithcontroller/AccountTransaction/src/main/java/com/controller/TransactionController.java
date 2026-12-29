package com.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;
import com.bean.Transactions;
import java.util.List;

import com.dao.AccountDAO;

@RestController
public class TransactionController {

	@Autowired
	private AccountDAO accountDao;

	@PostMapping("/performTransactionOnAccount/{accountNumber}")
	public ResponseEntity<Transactions> performTransactionOnAccount(@PathVariable int accountNumber, @RequestBody Transactions transaction) {
		return new ResponseEntity<>(accountDao.performTransactionOnAccount(accountNumber, transaction), HttpStatus.OK);
	}

	@GetMapping("/retrieveTransactionDetails/{accountNumber}/{startDate}/{endDate}")
	public ResponseEntity<List<Transactions>> retrieveTransactionDetails(@PathVariable int accountNumber,
			@PathVariable @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
			@PathVariable @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate)
	{
		return new ResponseEntity<>(accountDao.retrieveTransactionDetails(accountNumber, startDate, endDate), HttpStatus.OK);
	}

}
