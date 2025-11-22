package com.cts.enitity;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;


@Entity
@DiscriminatorValue("CURR")
public class CurrentAccount extends Account {

	private double dailyLimit;

	public double getDailyLimit() {
		return dailyLimit;
	}

	public void setDailyLimit(double dailyLimit) {
		this.dailyLimit = dailyLimit;
	}

	@Override
	public String toString() {
		return "CurrentAccount [dailyLimit=" + dailyLimit + ", getAccountNumber()=" + getAccountNumber()
				+ ", getHolderName()=" + getHolderName() + ", getBalance()=" + getBalance() + "]";
	}
	
}
