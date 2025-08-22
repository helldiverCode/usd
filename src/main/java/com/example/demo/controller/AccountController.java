package com.example.demo.controller;

import com.example.demo.dto.AccountDTO;
import com.example.demo.dto.CreateAccountRequest;
import com.example.demo.dto.ExchangeRequest;
import com.example.demo.service.AccountService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/account")
public class AccountController {

	private final AccountService accountService;

	public AccountController(AccountService accountService) {
		this.accountService = accountService;
	}

	@GetMapping("/{id}")
	public AccountDTO getAccount(@PathVariable Long id) {
		return accountService.fetchAccount(id);
	}

	@PostMapping
	@ResponseStatus(HttpStatus.CREATED)
	public AccountDTO createAccount(@RequestBody @Valid CreateAccountRequest request) {
		return accountService.createAccount(request);
	}

	@PostMapping("/{id}/exchange/usd")
	public AccountDTO exchangeUsdToPln(@PathVariable Long id, @RequestBody @Valid ExchangeRequest request) {
		return accountService.exchangeUsdToPln(id, request);
	}

	@PostMapping("/{id}/exchange/pln")
	public AccountDTO exchangePlnToUsd(@PathVariable Long id, @RequestBody @Valid ExchangeRequest request) {
		return accountService.exchangePlnToUsd(id, request);
	}
}


