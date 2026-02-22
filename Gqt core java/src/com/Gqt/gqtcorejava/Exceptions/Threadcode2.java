package com.Gqt.gqtcorejava.Exceptions;

public class Threadcode2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println(Thread.currentThread());
		Thread t1 = new Thread();
		System.out.println(t1);
		t1.start();
		System.out.println(Thread.currentThread());
	}

}
