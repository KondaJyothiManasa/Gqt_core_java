package com.Gqt.gqtcorejava.Inheritence;
class Parent {
	private int data1;
	private int data2;
	private int data3;
	int data4;
	int data5;
	int data6;
	 
	void allocate() {
		data1 = 10;
		data2 = 20;
		data3 = 30;
		data4 = 40;
		data5 = 50;
		data6 = 60;

	}
	void display() {
		System.out.println(data1);
		System.out.println(data2);
		System.out.println(data3);
		System.out.println(data4);
		System.out.println(data5);
		System.out.println(data6);

	}
 class child extends Parent {
	 
	 void modify() {
		 data1 = 100;
		 data2 = 200;
		 data3 = 300;
		 data4 = 400;
		 data5 = 500;
		 data6 = 600;		 
	 }
 }

}
public class InCode1 {
      
	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
