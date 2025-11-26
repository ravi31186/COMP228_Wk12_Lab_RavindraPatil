package com.rp.banking.application;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Scanner;

public class BankingApplication {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		int transactionCnt = 0;
		
		HashSet<BankAccount> accounts = new HashSet<>();
		

		System.out.println("== Create Bank Account ===");
		System.out.print("Enter Account Number => ");
		String accountNumber = sc.nextLine();
		
		System.out.print("Enter Account Holder Name => ");
		String name = sc.nextLine();
		
		System.out.print("Enter initial Balance => ");
		double balance = sc.nextDouble();
		
		BankAccount bankAcc = new BankAccount(accountNumber, name, balance);
		
		boolean accAdded = accounts.add(bankAcc);
		
		addAccount(accAdded);
		
		// Adding same account for duplicate check.
		boolean dupAccAdded = accounts.add(bankAcc);
		
		addAccount(dupAccAdded);
		
		System.out.println("Enter 5 credit transaction");
		for (int i = 0; i < 5; i++) {
			System.out.print("Enter credit trasaction " + (i + 1) + " => ");
			double creditAmt = sc.nextDouble();
			bankAcc.credit(creditAmt);
			transactionCnt++;
		}
		
		System.out.println("Account number => " + bankAcc.getAccountNumber() + " Final balace => " + bankAcc.getBalance());
		
		System.out.println("Enter 3 debit transaction");
		for (int i = 0; i < 3; i++) {
			System.out.print("Enter bebit trasaction " + (i + 1) + " => ");
			double debitAmt = sc.nextDouble();
			bankAcc.debit(debitAmt);
			transactionCnt++;
		}
		
		System.out.println("Total Transctions => " + transactionCnt);
		
		System.out.println("Account number => " + bankAcc.getAccountNumber() + " Final balace => " + bankAcc.getBalance());
		
		Iterator<BankAccount> account = accounts.iterator();
		while(account.hasNext()) {
			System.out.println(account.next());
		}
		
		sc.close();

	}
	
	private static void addAccount(boolean accAdded) {
		if(accAdded) {
			System.out.println("Account added to hasset");
		} else {
			System.out.println("Duplicate Account Found in hasset");
		}
	}

}
