package com.Gqt.gqtcorejava.Exceptions;
import java.util.Scanner;
class InvalidAccnoException extends Exception {
	private static final long serialVersionUID = 1L;

	@Override
	public String getMessage() {
		return "The provided accno does not match. Please try again";
	}
} 
class InvalidPinException extends Exception {
	private static final long serialVersionUID = 1L;
	@Override
	public String getMessage() {
		return "The provided pin does not match. Please try again";
	}
}
class Customer {
	private final int accno = 2345;
	private final int pin = 3579;
	int acc_new_num;
	int acc_new_pin;
	
	void collectionData() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the accno : ");
		acc_new_num = sc.nextInt();
		System.out.println("Enter the pin : ");
		acc_new_pin = sc.nextInt();
	}
	void vaildateUser() throws InvalidAccnoException,InvalidPinException  {
		if(accno==acc_new_num && pin==acc_new_pin) {
			System.out.println("Valid User");
		}
		else if(accno!=acc_new_num) {
			InvalidAccnoException iae = new InvalidAccnoException();
			System.out.println(iae.getMessage());
			throw iae;
	}
	else {
		InvalidPinException ipe = new InvalidPinException();
		System.out.println(ipe.getMessage());
		throw ipe;
	}
	}
}
class ATM {
	void customerCheck(Customer c) {
		try {
			c.collectionData();
			c.vaildateUser();
		}
		catch(InvalidPinException|InvalidAccnoException e) {
			try {
				c.collectionData();
				c.vaildateUser();
			}
			catch (InvalidPinException | InvalidAccnoException e1) {
				try {
					c.collectionData();
					c.vaildateUser();
				}
				catch (InvalidPinException | InvalidAccnoException e2) {
					System.out.println("Invalid User. User Blocked");
					System.exit(0);
				}
			}
		}
	}
}

public class Launch9 {

	public static void main(String[] args) {
		Customer c = new Customer();
		ATM atm = new ATM();
		atm.customerCheck(c);
		// TODO Auto-generated method stub
	}
}
	


