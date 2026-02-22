package com.Gqt.gqtcorejava.Exceptions;

import java.util.InputMismatchException;
import java.util.Scanner;

public class trycatch {
	public static void main(String[] args) {
		try {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Division Operation");
		System.out.println("Enter the first number : ");
		int num = sc.nextInt();
		System.out.println("Enter the second number : ");
		int den = sc.nextInt();
		int res = num/den;
		System.out.println("The result of diviison is =" +res);
		System.out.println("Division Operation is completed");
		System.out.println("-----------------------");
		System.out.println("Enter the array size : ");
		int size = sc.nextInt();
		int arr[] = new int[size];
		System.out.println("Enter the value of the array : ");
		int val = sc.nextInt();
		System.out.println("Enter the position of the value : ");
		int pos=sc.nextInt();
		arr[pos]=val;
		System.out.println("Operation completed");
		sc.close();
	}
		catch (InputMismatchException e1) {
			System.out.println("Please provide valid input");
		}
		catch(ArithmeticException e2) {
			System.out.println("Division by zero is not possible");
		}
		catch(NegativeArraySizeException e3) {
			System.out.println("Array size cannot be negative");
		}
		catch(ArrayIndexOutOfBoundsException e4) {
			System.out.println("Array index is out of bounds");
		}
catch (Exception e) {
	System.out.println("Exception handled");
		}
	}

}
