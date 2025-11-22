package com.cts.dao;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;import java.util.stream.Collector;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.cts.enitity.Account;
import com.cts.enitity.DebitCard;
import com.cts.repository.AccountRepository;
import com.cts.repository.DebitCardRepository;

@Repository
public class AccountDAO {
	
	@Autowired
	private AccountRepository acRepo;
	@Autowired
	private DebitCardRepository dRepo;
	
	
	public void addAcc(Account acc) {
		acRepo.save(acc);
	}
	public List<Account> getAllAccounts(){
		return acRepo.findAll();
	}
	
	public Account getAccById(int id) {
		return acRepo.findById(id).orElse(null);
	}
	public void deleteById(int id) {
		acRepo.deleteById(id);
	}
	public void assignDebitCard(DebitCard card, int accountNumber) {
		Account account = acRepo.findById(accountNumber).orElse(null);
		if(account==null) {
			System.out.println("Account number is invalid");
		}
		else if(account.getCard()!=null) {
			System.out.println("Account has already a debit card");
		}
		else {
		System.out.println("aaa "+account);
		account.setCard(card);
		card.setAccount(account);
		dRepo.save(card);
		System.out.println("Card is assigned to the account");
		acRepo.save(account);
		}
		}

}
