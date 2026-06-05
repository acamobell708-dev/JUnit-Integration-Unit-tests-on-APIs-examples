package utils;

public class TestUtils {

	public static final String TEXT_COLOR_GREEN = "\u001B[32m"; // from
																// https://www.geeksforgeeks.org/how-to-print-colored-text-in-java-console/
	public static final String TEXT_COLOR_RED = "\u001B[31m";
	public static final String TEXT_COLOR_RESET = "\u001B[0m";

	public static void testPassed() {

		System.out.print(TestUtils.TEXT_COLOR_GREEN + "All TC's passed" + TestUtils.TEXT_COLOR_RESET);
	

	}

	public static void testFailed(String testCase) {

		System.out.println(TestUtils.TEXT_COLOR_RED + "FAILED -- " + testCase + TestUtils.TEXT_COLOR_RESET);

	}

}
