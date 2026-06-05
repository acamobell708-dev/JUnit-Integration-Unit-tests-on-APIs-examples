package tests.unitTests;

import model.User;
import utils.TestUtils;

public class UserTest {

	public static void testUserConstructor() {

		// Building test user object
		String testUsername = "nathan@gmail.com";
		String testPassword = "password1234";
		String testFirstName = "Michael";
		String testLastName = "Farmer";
		String testMobileNumber = "0707070707";

		User testUser = new User(testUsername, testPassword, testFirstName, testLastName, testMobileNumber);

		// If else and assertion tests

		boolean allPassed = true;

		// username TC
		String testCaseUsername = "TC1-getUsername";
		if (!testUsername.equals(testUser.getUsername())) {

			/*
			 * defect 5 (propogated from defect 1): Exception in thread "main"
			 * java.lang.NullPointerException: Cannot invoke "String.equals(Object)" because
			 * the return value of "model.User.getFirstName()" is null at
			 * tests.UserTest.testUserConstructor(UserTest.java:56) at
			 * tests.UserTest.main(UserTest.java:101)
			 */

			// if (testUser.getUsername().equals(testUsername)) {

//			System.out.println(TestUtils.TEXT_COLOR_GREEN + "TC1-getUsername-Passed" + TestUtils.TEXT_COLOR_RESET);
//			TestUtils.testPassed(testCaseUsername);

//		} else {

//			System.out.println(TestUtils.TEXT_COLOR_RED + "TC1-getUsername-FAILED" + TestUtils.TEXT_COLOR_RESET);

			TestUtils.testFailed(testCaseUsername);
			allPassed = false;
		}

		// password
		String testCasePassword = "TC2-getPassword";
		if (!testPassword.equals(testUser.getPassword())) {

			// defect 6: FAILED -- TC2-getPassword
//		if (testPassword.equals("wrong"))

//			System.out.println(TestUtils.TEXT_COLOR_GREEN + "TC2-getPassword-Passed" + TestUtils.TEXT_COLOR_RESET);
//			TestUtils.testPassed(testCasePassword);

//		} else {

//			System.out.println(TestUtils.TEXT_COLOR_RED + "TC2-getPassword-FAILED" + TestUtils.TEXT_COLOR_RESET);
			TestUtils.testFailed(testCasePassword);
			allPassed = false;
		}

		// firstName
		String testCaseFirstName = "TC3-getFirstName";
		if (!testFirstName.equals(testUser.getFirstName())) {

//			System.out.println(TestUtils.TEXT_COLOR_GREEN + "TC3-getfirstName-Passed" + TestUtils.TEXT_COLOR_RESET);
//			TestUtils.testPassed(testCaseFirstName);

//		} else {

//			System.out.println(TestUtils.TEXT_COLOR_RED + "TC3-getfirstName-FAILED" + TestUtils.TEXT_COLOR_RESET);
			TestUtils.testFailed(testCaseFirstName);
			allPassed = false;

		}

		// lastName
		String testCaseLastName = "TC4-getLastName";
		if (!testLastName.equals(testUser.getLastName())) {

			// defect 7: FAILED -- TC4-getLastName
			// if (testLastName.equals(testUser.getFirstName())) {

//			System.out.println(TestUtils.TEXT_COLOR_GREEN + "TC4-getlastName-Passed" + TestUtils.TEXT_COLOR_RESET);
//			TestUtils.testPassed(testCaseLastName);

//		} else {

//			System.out.println(TestUtils.TEXT_COLOR_RED + "TC4-getlastName-FAILED" + TestUtils.TEXT_COLOR_RESET);
			TestUtils.testFailed(testCaseLastName);
			allPassed = false;
		}

		// mobileNumber
		String testCaseMobileNumber = "TC5-getMobileNumber";
		if (!testMobileNumber.equals(testUser.getMobileNumber())) {

//			System.out.println(TestUtils.TEXT_COLOR_GREEN + "TC5-getMobileNumber-Passed" + TestUtils.TEXT_COLOR_RESET);
//			TestUtils.testPassed(testCaseMobileNumber);

//		} else {

//			System.out.println(TestUtils.TEXT_COLOR_RED + "TC5-getMobileNumber-FAILED" + TestUtils.TEXT_COLOR_RESET);
			TestUtils.testFailed(testCaseMobileNumber);
			allPassed = false;

		}

		// ToDo 12 improvement test
		String invalidUsername = "nathan";

		String testCaseInvalidUser = "TC6-invalidEmailRejected";

		try {
			new User(invalidUsername, testPassword, testFirstName, testLastName, testMobileNumber);

			TestUtils.testFailed(testCaseInvalidUser);
			allPassed = false;

		} catch (IllegalArgumentException e) {

		}

		if (allPassed) {

			TestUtils.testPassed();
			System.out.println(TestUtils.TEXT_COLOR_GREEN + " for User Tests." + TestUtils.TEXT_COLOR_RESET);

		}

		// using assert's

		assert testUsername.equals(testUser.getUsername()) : "Username mismatch";
		assert testPassword.equals(testUser.getPassword()) : "Password mismatch";
		assert testFirstName.equals(testUser.getFirstName()) : "Firstname mismatch";
		assert testLastName.equals(testUser.getLastName()) : "Lastname mismatch";
		assert testMobileNumber.equals(testUser.getMobileNumber()) : "Mobile number mismatch";

		System.out.println(TestUtils.TEXT_COLOR_GREEN + "All Java assertions in the test suite passed.");

	}

	public static void main(String[] args) {

		testUserConstructor();

	}

}
