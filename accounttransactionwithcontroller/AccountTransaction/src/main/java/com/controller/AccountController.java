package com.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.bean.Account;

import com.dao.AccountDAO;

@RestController
public class AccountController {

	@Autowired
	private AccountDAO accountDao;

	@PostMapping("/addAccount")
	public ResponseEntity<Account> addAccount(@RequestBody Account account) {
		return new ResponseEntity<>(accountDao.addAccount(account), HttpStatus.OK);
	}

}
