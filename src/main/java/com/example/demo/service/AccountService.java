package com.example.demo.service;

import com.example.demo.dto.AccountDTO;
import com.example.demo.dto.CreateAccountRequest;
import com.example.demo.dto.ExchangeRequest;
import com.example.demo.enity.Account;
import com.example.demo.repository.AccountRepository;
import com.example.demo.util.NBPUtill;
import com.example.demo.exception.AccountRequestException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.Optional;

@Service
public class AccountService {

	private final AccountRepository accountRepository;

	public AccountService(AccountRepository accountRepository) {
		this.accountRepository = accountRepository;
	}

	public AccountDTO createAccount(CreateAccountRequest request) {
		Account account = new Account();
		account.setFirstName(request.getFirstName());
		account.setLastName(request.getLastName());
		account.setPlnAmount(request.getPlnAmount());
		account.setUsdAmount(BigDecimal.ZERO);
		Account saved = accountRepository.save(account);
		return toDto(saved);
	}

	public AccountDTO fetchAccount(Long id) {
		Account account = getExistingAccount(id);
		return toDto(account);
	}

	@Transactional
	public AccountDTO exchangeUsdToPln(Long pathId, ExchangeRequest request) {
		validateIdsMatch(pathId, request.getId());
		Account account = getExistingAccount(pathId);
		BigDecimal amountUsd = request.getAmount();
		if (account.getUsdAmount().compareTo(amountUsd) < 0) {
			throw new AccountRequestException("Insufficient USD funds");
		}
		NBPUtill.UsdPlnRate rate = NBPUtill.getUsdToPlnRate();
		BigDecimal plnIncrease = amountUsd.multiply(rate.bid()).setScale(4, java.math.RoundingMode.HALF_UP);
		account.setUsdAmount(account.getUsdAmount().subtract(amountUsd));
		account.setPlnAmount(account.getPlnAmount().add(plnIncrease));
		Account saved = accountRepository.save(account);
		return toDto(saved);
	}

	@Transactional
	public AccountDTO exchangePlnToUsd(Long pathId, ExchangeRequest request) {
		validateIdsMatch(pathId, request.getId());
		Account account = getExistingAccount(pathId);
		BigDecimal amountPln = request.getAmount();
		if (account.getPlnAmount().compareTo(amountPln) < 0) {
			throw new AccountRequestException("Insufficient PLN funds");
		}
		NBPUtill.UsdPlnRate rate = NBPUtill.getUsdToPlnRate();
		BigDecimal usdIncrease = amountPln.divide(rate.ask(), 4, java.math.RoundingMode.HALF_UP);
		account.setPlnAmount(account.getPlnAmount().subtract(amountPln));
		account.setUsdAmount(account.getUsdAmount().add(usdIncrease));
		Account saved = accountRepository.save(account);
		return toDto(saved);
	}

	private AccountDTO toDto(Account account) {
		AccountDTO dto = new AccountDTO();
		dto.setId(account.getId());
		dto.setFirstName(account.getFirstName());
		dto.setLastName(account.getLastName());
		dto.setPlnAmount(account.getPlnAmount());
		dto.setUsdAmount(account.getUsdAmount());
		return dto;
	}

	private void validateIdsMatch(Long pathId, Long bodyId) {
		if (pathId == null || bodyId == null || !pathId.equals(bodyId)) {
			throw new AccountRequestException("Path id and body id must match");
		}
	}

	private Account getExistingAccount(Long id) {
		Optional<Account> accountOpt = accountRepository.findById(id);
		return accountOpt.orElseThrow(() -> new AccountRequestException("Account not found"));
	}
}


