package controller;

import java.util.Vector;

import model.User;
import model.Account;
import model.Transaction;

public class UserController {

	public static Vector<User> loadUserData() {

		Vector<User> users = new Vector<User>();
		// structure of each record: username (email address), password, first_name,
		// last_name, mobile_number

		// in the ideal case (real deployment of the app), we will read from file or
		// database, but let's hard-code for now
		User aUser = new User("mike", "my_passwd", "Mike", "Smith", "07771234567");
		users.add(aUser);

		aUser = new User("james.cameron@gmail.com", "angel", "James", "Cameron", "07777654321");
		users.add(aUser);

		aUser = new User("julia.roberts@gmail.com", "change_me", "Julia", "roberts", "07770123456");
		users.add(aUser); // an intentional defect

		return users;

	}

	public static void printAllUsers(Vector<User> users) {
		System.out.println("There are: " + users.size() + " users in the system.");
		System.out.println(String.format("%-25s| %-15s| %-15s| %-15s| %-15s", "username", "password", "first_name",
				"last_name", "mobile_number"));
		System.out
				.println("-------------------------------------------------------------------------------------------");
		for (int i = 0; i < users.size(); i++)
			System.out.println(users.get(i).toString());
		System.out.println();
	}

	public static double getTotalUserBalance(Vector<Account> accounts, Vector<Transaction> transactions,
			String Username) {

		double total = 0.0;

		for (int i = 0; i < accounts.size(); i++) {

			Account a = accounts.get(i);

			if (a.getUsernameOfAccountHolder().equals(Username)) {

				total += AccountController.getBalance(accounts, transactions, a.getAccountNumber());

			}

		}

		return total;

	}

}
