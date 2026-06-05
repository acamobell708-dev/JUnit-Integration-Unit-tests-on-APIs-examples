package controller;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Vector;

import model.Account;
import model.Transaction;

public class AccountController {

	public static boolean accountExists(Vector<Account> accounts, String accountNumber) {

		for (int i = 0; i < accounts.size(); i++) {

			if (accounts.get(i).getAccountNumber().equals(accountNumber)) {

				return true;

			}

		}

		return false;

	}

	public static void addTransaction(Vector<Transaction> transactions, String accountNumber, double amount) {

		if (amount == 0.0) {

			throw new IllegalArgumentException("Must not be zero!");

		} else {

			Transaction aTransaction = new Transaction(accountNumber, amount, Calendar.getInstance().getTime());
			transactions.add(aTransaction);

		}

	}

	public static double getBalance(Vector<Transaction> transactions, String accountNumber) {

		double balance = 0.0;
		

		for (int i = 0; i < transactions.size(); i++) {

			Transaction t = transactions.get(i);

			if (t.getAccountNumber().equals(accountNumber)) {

				balance += t.getTransactionAmount();

			}

		}

		return balance;

	}
	
	public static double getBalance(Vector<Account> accounts, Vector<Transaction> transactions, String accountNumber) {
		
		if (!accountExists(accounts, accountNumber)) {
			
			throw new  IllegalArgumentException("Account does not exist");
			
		}
		
		return getBalance(transactions, accountNumber);
		
	}

	public static Vector<Account> loadAccountData() {

		Vector<Account> accounts = new Vector<Account>();

		// structure of each record:
		// account number, username (email) of account holder, account type (Standard or
		// Saving), account_opening_date

		// in the ideal case, we will read from file or database, but let's hard-code
		// for now
		Account anAccount;
		try {
			anAccount = new Account("5495-1234", "mike", "Standard",
					new SimpleDateFormat("dd/MM/yyyy").parse("20/08/2019"));
			accounts.add(anAccount);

			anAccount = new Account("5495-1239", "mike", "Standard",
					new SimpleDateFormat("dd/MM/yyyy").parse("20/08/2020"));
			accounts.add(anAccount);

			anAccount = new Account("5495-1291", "mike", "Saving",
					new SimpleDateFormat("dd/MM/yyyy").parse("21/07/2019"));
			accounts.add(anAccount);

			anAccount = new Account("5495-6789", "David.McDonald@gmail.com", "Saving",
					new SimpleDateFormat("dd/MM/yyyy").parse("20/08/2019"));
			accounts.add(anAccount);

		} catch (ParseException e) {
			e.printStackTrace();
		}

		return accounts;
	}

	public static void printAllAccounts(Vector<Account> accounts, Vector<Transaction> transactions) {
		System.out.println("There are: " + accounts.size() + " accounts in the system.");
		// System.out.println("Account_number | username_of_account_holder |
		// account_type | account_opening_date");

		System.out.println(String.format("%-10s| %-30s| %-10s| %-15s| %-15s", "Account #", "username_of_account_holder",
				"type", "opening_date", "Balance"));
		System.out.println("--------------------------------------------------------------------------------");

		for (int i = 0; i < accounts.size(); i++)
			System.out.println(
					accounts.get(i).toString() + "| $" + getBalance(accounts, transactions, accounts.get(i).getAccountNumber()));

		System.out.println();
	}

}
