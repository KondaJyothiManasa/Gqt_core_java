package com.Gqt.gqtcorejava.wrapper;

public class Wrapper2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Float Wrapper Class");
		float f =123.123f;
		Float f1 = new Float(f);
		System.out.println(f1.getClass());
		System.out.println("The value in float = "+f1);
		System.out.println("------------");
		System.out.println("Double Wrapper Class");
		double d =1234567.127;
		Double d1 = new Double(d);
		System.out.println(d1.getClass());
		System.out.println("The value in double = "+d1);
		System.out.println("------------");



	}

}
