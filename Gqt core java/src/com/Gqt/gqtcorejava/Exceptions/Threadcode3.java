package com.Gqt.gqtcorejava.Exceptions;
import java.util.Scanner;
public class Threadcode3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Addition Operation Started");
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the num-1 : ");
		int add1 = sc.nextInt();
		System.out.println("Enter the num-2 : ");
		int add2 = sc.nextInt();
		int res1 = add1+add2;
		System.out.println(res1);
		System.out.println("Addition Operation Completed");
		System.out.println("Subtraction Operation Strated");
		System.out.println("Enter the num-1 : ");
		int sub1 = sc.nextInt();
		System.out.println("Enter the num-2 : ");
		int sub2 = sc.nextInt();
		int res2 = sub1-sub2;
		System.out.println(res2);
		System.out.println("Multiplication Operation Strated");
		System.out.println("Enter the num-1 : ");
		int mul1 = sc.nextInt();
		System.out.println("Enter the num-2 : ");
		int mul2 = sc.nextInt();
		int res3 = mul1*mul2;
		System.out.println(res3);
	}

}
