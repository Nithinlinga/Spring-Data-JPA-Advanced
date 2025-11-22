package com.cts.enitity;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
@Entity
@DiscriminatorValue("SAV")
public class SavingsAccount extends Account {
	
	private double minimumBalance;

	public double getMinimumBalance() {
		return minimumBalance;
	}

	public void setMinimumBalance(double minimumBalance) {
		this.minimumBalance = minimumBalance;
	}

	@Override
	public String toString() {
		return "SavingsAccount [minimumBalance=" + minimumBalance + ", getAccountNumber()=" + getAccountNumber()
				+ ", getHolderName()=" + getHolderName() + ", getBalance()=" + getBalance() + "]";
	}

}
