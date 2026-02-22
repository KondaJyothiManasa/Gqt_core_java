package com.Gqt.gqtcorejava.variables;
class Calculator {
	void add() {
		int a = 20;
		int b = 30;
		int res = a+b;
		System.out.println(res);
	}
	void sub(int m, int n) {
		int res = m - n;
		System.out.println(res);
	}
	int mul() {
		int a = 10;
		int b = 20;
		int res = a * b;
		return res;
	}
	int div(int m, int n) {
		int res = m/n;
		return res;
	}
}

public class MainCode {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Calculator c = new Calculator();
		c.add();
		c.sub(80,30);
		int res1 = c.mul();
		System.out.println(res1);
		int res2 = c.div(90, 5);
		System.out.println(res2);

	}

}
