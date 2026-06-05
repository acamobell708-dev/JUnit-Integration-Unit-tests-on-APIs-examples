package tests.systemTests;

import java.util.Vector;

import utils.TestUtils;
import controller.AccountController;
import controller.UserController;
import model.User;
import model.Account;
import model.Transaction;

public class SimpleBankingAppTest {

	// system under test (SUT):
	// static SimpleBankingApp mainApp = new SimpleBankingApp ();

	// this test method (test case) verifies if the data load feature of the class
	// (unit or component)
	// under test (UUT) works properly
	public static void testLoadData() {
		// Reminder: the classical Four-Phase test pattern
		// (Setup-Exercise-Verify-Teardown
		// http://xunitpatterns.com/Four%20Phase%20Test.html

		// 1-Setup phase:

		// 2-Exercise phase

		Vector<User> users = UserController.loadUserData();
		Vector<Account> accounts = AccountController.loadAccountData();

		// 3-Verify phase
		// we see in the load function of the UUT that we have loaded 3 users, so let's
		// verify that
		if (users.size() == 3)
			System.out.println(
					TestUtils.TEXT_COLOR_GREEN + "testLoadData: loadUserData: TC1 passed" + TestUtils.TEXT_COLOR_RESET);
		else
			System.out.println(
					TestUtils.TEXT_COLOR_RED + "testLoadData: loadUserData: TC1 FAILED" + TestUtils.TEXT_COLOR_RESET);

		// The above only verification is basic (simple, weak)
		// To do STRONGER verification, we would need more assertions for user names and
		// account balances, etc.

		if (accounts.size() == 4)
			System.out.println(TestUtils.TEXT_COLOR_GREEN + "testLoadData: loadAccountData: TC2 passed"
					+ TestUtils.TEXT_COLOR_RESET);
		else
			System.out.println(TestUtils.TEXT_COLOR_RED + "testLoadData: loadAccountData: TC2 FAILED"
					+ TestUtils.TEXT_COLOR_RESET);

		// 4-Teardown phase: if our goal was to only test the load, as Teardown
		// (mainApp.accounts)
		// we would have deleted the loaded deleted from memory (variables users, and
		// accounts), but we want
		// to use those data in the other tests, thus, we do not do any Teardown in this
		// test case
	}

	// this test method (test case) verifies if the Deposit feature works properly
	public static void testDeposits() {
		// 1-Setup phase

		Vector<Transaction> transactions = new Vector<Transaction>();

		double balanceBefore = AccountController.getBalance(transactions, "5495-1234");
		double depositAmount = 50.21;

		// 2-Exercise phase
		AccountController.addTransaction(transactions, "5495-1234", depositAmount);
		double balanceAfter = AccountController.getBalance(transactions, "5495-1234");

		// 3-verify
		assert balanceBefore + depositAmount == balanceAfter;
		if (balanceBefore + depositAmount == balanceAfter)
			System.out.println(TestUtils.TEXT_COLOR_GREEN + "testDeposits: TC3 passed" + TestUtils.TEXT_COLOR_RESET);
		else {
			System.out.println(TestUtils.TEXT_COLOR_RED
					+ "testDeposits: TC3 FAILED XXX: balanceBefore + depositAmount != balanceAfter");
			System.out.format("testDeposits: balanceBefore = %.2f ; depositAmount = %.2f ; balanceAfter = %.2f %s\n",
					balanceBefore, depositAmount, balanceAfter, TestUtils.TEXT_COLOR_RESET);
		}

		// 4-tear-down: put the system state back in where it was
		// read more about the tear-down phase of test cases:
		// http://xunitpatterns.com/Four%20Phase%20Test.html
		AccountController.addTransaction(transactions, "5495-1234", -depositAmount);
	}

	// this test method (test case) verifies if the Withdraw feature works properly

	public static void testWithdrawals() {

		// 1-Setup phase

		Vector<Transaction> transactions = new Vector<Transaction>();

		double balanceBefore = AccountController.getBalance(transactions, "5495-1234");
		double withdrawalAmount = 50.00;

		// 2-Exercise phase

		AccountController.addTransaction(transactions, "5495-1234", -withdrawalAmount);
		double balanceAfter = AccountController.getBalance(transactions, "5495-1234");

		// 3-verify

		assert balanceBefore - withdrawalAmount == balanceAfter;
		if (balanceBefore - withdrawalAmount == balanceAfter)
			System.out.println(TestUtils.TEXT_COLOR_GREEN + "testWithdrawals: TC4 passed" + TestUtils.TEXT_COLOR_RESET);
		else {
			System.out.println(TestUtils.TEXT_COLOR_RED
					+ "testWithdrawals: TC4 FAILED XXX: balanceBefore - withdrawalAmount != balanceAfter");
			System.out.format(
					"testWithdrawals: balanceBefore = %.2f ; withdrawalAmount = %.2f ; balanceAfter = %.2f %s\n",
					balanceBefore, withdrawalAmount, balanceAfter, TestUtils.TEXT_COLOR_RESET);
		}

		// 4-tear-down

		AccountController.addTransaction(transactions, "5495-1234", withdrawalAmount);

	}
	public static void testAddTransactionRejectsZero() {
		// 1-Setup phase
		Vector<Transaction> transactions = new Vector<Transaction>();
		String accountNumber = "5495-1234";
		double invalidAmount = 0.00;

		// correct path is seeing an exception
		try {
			AccountController.addTransaction(transactions, accountNumber, invalidAmount);

			
			System.out.println(TestUtils.TEXT_COLOR_RED
					+ "testAddTransactionRejectsZero: TC5 FAILED"
					+ TestUtils.TEXT_COLOR_RESET);

		} catch (Exception e) {
			// Expected behavior: exception is thrown -> PASS
			System.out.println(TestUtils.TEXT_COLOR_GREEN
					+ "testAddTransactionRejectsZero: TC5 passed "
					+ TestUtils.TEXT_COLOR_RESET);
		}
		
	}
	
	public static void testGetBalanceRejectsUnkownAccount() {
		
		Vector<Transaction> transactions = new Vector<Transaction>();
		Vector<Account> accounts = AccountController.loadAccountData();
		
		try {
			AccountController.getBalance(accounts, transactions, "1234-1234");

			
			System.out.println(TestUtils.TEXT_COLOR_RED
					+ "testGetBalanceRejectsUnkownAccount: TC6 FAILED"
					+ TestUtils.TEXT_COLOR_RESET);

		} catch (Exception e) {
			// Expected behavior: exception is thrown -> PASS
			System.out.println(TestUtils.TEXT_COLOR_GREEN
					+ "testGetBalanceRejectsUnkownAccount: TC6 passed"
					+ TestUtils.TEXT_COLOR_RESET);
		}
		
	}
	
	public static void testGetTotalUserBalance() {
		
		Vector<Transaction> transactions = new Vector<Transaction>();
		Vector<Account> accounts = AccountController.loadAccountData();
		
		AccountController.addTransaction( transactions, "5495-1234", 200.00);
		AccountController.addTransaction( transactions, "5495-1234", 200.00);
		
		double total = UserController.getTotalUserBalance(accounts, transactions, "mike");
		
		if (total == 400)
			System.out.println(TestUtils.TEXT_COLOR_GREEN + "getTotalUserBalance: TC7 passed" + TestUtils.TEXT_COLOR_RESET);
		else {
			System.out.println(TestUtils.TEXT_COLOR_RED
					+ "getTotalUserBalance: TC7 FAILED");
			
		}
		
	}
	
		
	public static void main(String[] args) {
		// we need to call our test cases (methods)
		testLoadData();
		testDeposits();
		testWithdrawals();
		testAddTransactionRejectsZero();
		testGetBalanceRejectsUnkownAccount();
		testGetTotalUserBalance();
		// method (test case)
	}
}
