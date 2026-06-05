package app;

import java.util.Vector;

import controller.AccountController;
import controller.UserController;
import model.User;
import model.Account;
import model.Transaction;

public class SimpleBankingApp {

	private Vector<User> users = new Vector<User>();
	private Vector<Account> accounts = new Vector<Account>();
	private Vector<Transaction> transactions = new Vector<Transaction>();

	public static void main(String[] args) {

		SimpleBankingApp app = new SimpleBankingApp();
		
		app.users = UserController.loadUserData();
		UserController.printAllUsers(app.users);
		

		app.accounts= AccountController.loadAccountData();
		// let's print them all to see if they have been loaded (populated) properly
		System.out.println("Accounts: initial state, after loading...");
		AccountController.printAllAccounts(app.accounts, app.transactions);

		// let's do some activities on the populated accounts, add transactions, etc.
		// Deposit: adding a transaction with a positive value
		// Withdraw: adding a transaction with a negative value
		AccountController.addTransaction(app.transactions, "5495-1234", -50.21);
		System.out.println("Account: after the 1st addTransaction function call...");
		AccountController.printAllAccounts(app.accounts, app.transactions);

		// and some more activities on the accounts
		AccountController.addTransaction(app.transactions,"5495-1234", 520.00);
		AccountController.addTransaction(app.transactions,"9999-1111", 21.00); // it seems this account does not exist in the loaded (populated) data,
											// but the addTransaction does not do that check, need to improve that
											// function in future
		// let's print the accounts and their balance to see if the above transaction
		// have impacted their balances
		System.out.println("Account: after the 2nd/3rd addTransaction function calls...");
		AccountController.printAllAccounts(app.accounts, app.transactions);

	}

}
