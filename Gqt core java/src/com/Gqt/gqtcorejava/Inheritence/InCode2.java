package com.Gqt.gqtcorejava.Inheritence;
class Animal {
	String name;
	String color;
	String country;
	int age;
	public Animal() {
		name = "Animal-1";
		color = "Black-White";
		country = "World";
		age = 1;
	}
	public Animal(String name,String color,String country,int age) {
		this.name = name;
		this.color = color;
		this.country = country;
		this.age = age;
	}

	void display() {
		System.out.println(name);
		System.out.println(color);		
		System.out.println(country);
		System.out.println(age);
	}
}
	class Tiger extends Animal {
		public Tiger() {
			super();
		}
	}
	class Elephant extends Animal {
		public Elephant() {
			super("Jamboo", "black", "india", 16);
		}
	}
public class InCode2 {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Tiger tiger = new Tiger();
		tiger.display();
		System.out.println("-------");
		Elephant elephant = new Elephant();
		elephant.display();

	}

}
