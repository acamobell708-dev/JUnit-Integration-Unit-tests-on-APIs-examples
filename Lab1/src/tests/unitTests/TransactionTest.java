package tests.unitTests;

import java.util.Date;

import model.Transaction;
import utils.TestUtils;

public class TransactionTest {

	public static void testTransactionConstructor() {

		String testAccountNumber = "ACC123456";
		Double testTransactionAmount = 500.50;
		Date testTransactionDate = new Date();

		Transaction testTransaction = new Transaction(testAccountNumber, testTransactionAmount, testTransactionDate);

		boolean allPassed = true;

		// AccountNumber TC
		String testCaseAccountNumber = "TC1-getAccountNumber";
		if (!testAccountNumber.equals(testTransaction.getAccountNumber())) {

			TestUtils.testFailed(testCaseAccountNumber);
			allPassed = false;
		}

		// AccountHolder TC
		String testCaseTransactionAmount = "TC2-getTransactionAmount";
		if (!testTransactionAmount.equals(testTransaction.getTransactionAmount())) {

			TestUtils.testFailed(testCaseTransactionAmount);
			allPassed = false;
		}

		// AccountHolder TC
		String testCaseTransactionDate = "TC3-getTransactionDate";
		if (!testTransactionDate.equals(testTransaction.getTransactionDate())) {

			TestUtils.testFailed(testCaseTransactionDate);
			allPassed = false;
		}

		///////////////
		if (allPassed) {

			TestUtils.testPassed();
			System.out.println(TestUtils.TEXT_COLOR_GREEN + " for Transaction Tests." + TestUtils.TEXT_COLOR_RESET);

		}

		// using assert's

		assert testAccountNumber.equals(testTransaction.getAccountNumber()) : "Account number mismatch";
		assert testTransactionAmount.equals(testTransaction.getTransactionAmount()) : "Transaction amount mismatch";
		assert testTransactionDate.equals(testTransaction.getTransactionDate()) : "Transaction date mismatch";

		System.out.println(TestUtils.TEXT_COLOR_GREEN + "All Java assertions in the test suite passed.");

	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		testTransactionConstructor();

	}

}
