package com.Gqt.gqtcorejava.constructors;

class Calculator{
	int add(int a,int b) {
		return a+b;
	}
	float add(float a,float b) {
		return a+b;
	}
	double add(double a,double b) {
		return a+b;
	}
	float add(float a,int b) {
		return a+b;
	}
	float add(int a,float b) {
		return a+b;
	}
	double add(int a,double b) {
		return a+b;
	}
	double add(double a,int b) {
		return a+b;
	}
}
public class Moverload {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Calculator c=new Calculator();
		int a=10,b=20;
		float m=23.5f,n=34.5f;
		double p=345.678,q=987.654;
		int r=c.add(a,b);
		System.out.println(r);
		System.out.println();
		float r1=c.add(m,n);
		System.out.println(r1);
		System.out.println();
		double r2=c.add(p,q);
		System.out.println(r2);
		System.out.println();
		float r3=c.add(a,n);
		System.out.println(r3);
		System.out.println();
		float r4=c.add(m,b);
		System.out.println(r4);
		System.out.println();
		double r5=c.add(p,b);
		System.out.println(r5);
		System.out.println();
		double r6=c.add(a,q);
		System.out.println(r6);
		
		

	}

}