package com.Gqt.gqtcorejava.wrapper;

public class Wrapper1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Byte Wraper Class");
		byte b =125;
		Byte b1 = new Byte(b);
		System.out.println(b1.getClass());
		System.out.println("The value in Byte = "+b1);
		System.out.println("------------");
		System.out.println("Short Wrapper Class");
		short s =12345;
		Short s1 = new Short(s);
		System.out.println(s1.getClass());
		System.out.println("The value in Short = "+s1);
		System.out.println("------------");
		System.out.println("Int Wrapper Class");
		int i =123456;
		Integer i1 = new Integer(i);
		System.out.println(i1.getClass());
		System.out.println("The value in Int = "+i1);
		System.out.println("------------");
		System.out.println("Long Wrapper Class");
		long l =123456789l;
		Long l1 = new Long(i);
		System.out.println(l1.getClass());
		System.out.println("The value in Long = "+l1);
		System.out.println("------------");
		System.out.println("Char Wrapper Class");
		char c ='E';
		Character c1 = new Character(c);
		System.out.println(c1.getClass());
		System.out.println("The value in Char = "+c1);
		System.out.println("------------");
		System.out.println("String Wrapper Class");
		String st ="Elephant";
		String st1 = new String(st);
		System.out.println(s1.getClass());
		System.out.println("The value in String = "+st1);
		System.out.println("------------");




	}

}
