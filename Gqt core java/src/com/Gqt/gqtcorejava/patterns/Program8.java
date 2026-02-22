package com.Gqt.gqtcorejava.patterns;
/*
 *  1 1 1 1 1
 *  2 2 2 2 2
 *  3 3 3 3 3
  *  4 4 4 4 4
   * 5 5 5 5 5
   */
import java.util.Scanner;
public class Program8 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the size : ");
		int n = sc.nextInt();
		for(int i=1;i<=n;i++) {
			for(int j=1;j<=n;j++) {
				System.out.print(i+" ");
			}
			System.out.println();
		}

	}

}
