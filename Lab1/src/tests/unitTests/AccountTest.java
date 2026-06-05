package tests.unitTests;

import model.Account;
import utils.TestUtils;
import java.util.Date;

public class AccountTest {

	public static void testAccountConstructor() {

		String testAccountNumber = "ACC123456";
		String testUsernameOfAccountHolder = "MichaelsUserName";
		String testAccountType = "Savings";
		Date testAccountOpeningDate = new Date();

		Account testAccount = new Account(testAccountNumber, testUsernameOfAccountHolder, testAccountType,
				testAccountOpeningDate);

		boolean allPassed = true;

		// AccountNumber TC
		String testCaseAccountNumber = "TC1-getAccountNumber";
		if (!testAccountNumber.equals(testAccount.getAccountNumber())) {

			TestUtils.testFailed(testCaseAccountNumber);
			allPassed = false;
		}

		// AccountHolder TC
		String testCaseAccountHolder = "TC2-getUsernameOfAccountHolder";
		if (!testUsernameOfAccountHolder.equals(testAccount.getUsernameOfAccountHolder())) {

			TestUtils.testFailed(testCaseAccountHolder);
			allPassed = false;
		}

		// AccountType TC
		String testCaseAccountType = "TC3-getAccountType";
		if (!testAccountType.equals(testAccount.getAccountType())) {

			TestUtils.testFailed(testCaseAccountType);
			allPassed = false;
		}

		// AccountType TC
		String testCaseAccountOpeningDate = "TC4-getAccountOpeningDate";
		if (!testAccountOpeningDate.equals(testAccount.getAccountOpeningDate())) {

			TestUtils.testFailed(testCaseAccountOpeningDate);
			allPassed = false;
		}

		///////////////
		if (allPassed) {

			TestUtils.testPassed();
			System.out.println(TestUtils.TEXT_COLOR_GREEN + " for Account Tests." + TestUtils.TEXT_COLOR_RESET);

		}

		// using assert's

		assert testAccountNumber.equals(testAccount.getAccountNumber()) : "Account number mismatch";
		assert testUsernameOfAccountHolder.equals(testAccount.getUsernameOfAccountHolder()) : "Username mismatch";
		assert testAccountType.equals(testAccount.getAccountType()) : "Account type mismatch";
		assert testAccountOpeningDate.equals(testAccount.getAccountOpeningDate()) : "Account open date mismatch";

		System.out.println(TestUtils.TEXT_COLOR_GREEN + "All Java assertions in the test suite passed.");

	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		testAccountConstructor();

	}

}
