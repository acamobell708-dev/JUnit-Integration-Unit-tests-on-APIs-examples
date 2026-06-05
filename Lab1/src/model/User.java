package model;

public class User {

	private String username; // email address
	private String password;
	private String firstName;
	private String lastName;
	private String mobileNumber;

	// constructor

	public User(String username, String password, String firstName, String lastName, String mobileNumber) {
		super();
		
		String regexPattern = "^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$";
		if(!username.matches(regexPattern)) {
			
			throw new IllegalArgumentException("Username must be an email");
		}

		// defect 2: FAILED -- TC1-getUsername FAILED -- TC2-getPassword
//		this.username = password;
//		this.password = username;

		this.username = username;
		this.password = password;

		// defect 1: FAILED -- TC3-getFirstName
//      //this.firstName = firstName;

		this.firstName = firstName;

		this.lastName = lastName;

		// defect 3: FAILED -- TC5-getMobileNumber
//		this.mobileNumber = "123456789";
		this.mobileNumber = mobileNumber;

		// hardcoded fail condition
		// this.username = "Nathan";
	}

	// getters and setters

	// defect 4: FAILED -- TC1-getUsername
//	public String getUsername() {
//		return password;
//	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public String getFirstName() {
		return firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public String getLastName() {
		return lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	public String getMobileNumber() {
		return mobileNumber;
	}

	public void setMobileNumber(String mobileNumber) {
		this.mobileNumber = mobileNumber;
	}

	@Override
	public String toString() {

		return String.format("%-25s| %-15s| %-15s| %-15s| %-15s",

				username, password, firstName, lastName, mobileNumber);

	}

}
