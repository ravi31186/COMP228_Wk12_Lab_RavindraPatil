package com.rp.banking.application;

public class BankAccount {
	 private String accountNumber;
	 private String holderName;
	 private double balance;
	 
	 public BankAccount(String accountNumber, String holderName, double balance) {
		 this.accountNumber = accountNumber;
		 this.holderName = holderName;
		 this.balance = balance;
	 }

	 public String getAccountNumber() {
		 return accountNumber;
	 }

	 public String getHolderName() {
		 return holderName;
	 }

	 public double getBalance() {
		 return balance;
	 }
	 
	 public void credit(double amount) {
		 this.balance = this.balance + amount;
	 }
	 
	 public void debit(double amount) {
		 this.balance = this.balance - amount;
	 }

	 @Override
	 public String toString() {
		return "BankAccount [accountNumber=" + accountNumber + ", holderName=" + holderName + ", balance=" + balance + "]";
	 }
	 
	 public void addNewAccount() {
		 
	 }
	 
	 
	 
	 

}
