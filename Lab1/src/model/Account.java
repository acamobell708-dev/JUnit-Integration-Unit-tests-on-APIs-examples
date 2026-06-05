package model;

import java.util.Date;
import java.text.SimpleDateFormat;

public class Account {

	private String accountNumber;
	private String usernameOfAccountHolder;
	private String accountType;
	private Date accountOpeningDate;

	public Account(String accountNumber, String usernameOfAccountHolder, String accountType, Date accountOpeningDate) {
		super();
		this.accountNumber = accountNumber;
		this.usernameOfAccountHolder = usernameOfAccountHolder;
		this.accountType = accountType;
		this.accountOpeningDate = accountOpeningDate;
	}

	public String getAccountNumber() {
		return accountNumber;
	}

	public void setAccountNumber(String accountNumber) {
		this.accountNumber = accountNumber;
	}

	public String getUsernameOfAccountHolder() {
		return usernameOfAccountHolder;
	}

	public void setUsernameOfAccountHolder(String usernameOfAccountHolder) {
		this.usernameOfAccountHolder = usernameOfAccountHolder;
	}

	public String getAccountType() {
		return accountType;
	}

	public void setAccountType(String accountType) {
		this.accountType = accountType;
	}

	public Date getAccountOpeningDate() {
		return accountOpeningDate;
	}

	public void setAccountOpeningDate(Date accountOpeningDate) {
		this.accountOpeningDate = accountOpeningDate;
	}

	public String toString() {

		SimpleDateFormat sdf = new SimpleDateFormat("(MMM dd, yyyy)");

		return String.format("%-10s| %-30s| %-10s| %-15s",

				accountNumber, usernameOfAccountHolder, accountType, sdf.format(accountOpeningDate));

	}

}
