package com.cts.enitity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;

import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name="debitcard")
public class DebitCard {
  @Id
  private int cardNumber;
  private int cvvNumber;
  private String expiry;
  @OneToOne
  @JoinColumn(name="acno")
  private Account account;
  
public int getCardNumber() {
	return cardNumber;
}
public void setCardNumber(int cardNumber) {
	this.cardNumber = cardNumber;
}
public int getCvvNumber() {
	return cvvNumber;
}
public void setCvvNumber(int cvvNumber) {
	this.cvvNumber = cvvNumber;
}
public String getExpiry() {
	return expiry;
}
public void setExpiry(String expiry) {
	this.expiry = expiry;
}
public Account getAccount() {
	return account;
}
public void setAccount(Account account) {
	this.account = account;
}
  
}