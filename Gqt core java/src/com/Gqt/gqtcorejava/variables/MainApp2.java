package com.Gqt.gqtcorejava.variables;
class Dog {
	String name;
	String color;
	int age;
	int cost;
	String breed;
	void display() {
		System.out.println(name);
		System.out.println(color);
		System.out.println(age);
		System.out.println(cost);
		System.out.println(breed);
	}
}

public class MainApp2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Dog d1 = new Dog();
		d1.display();
		d1.name="Rocky";
		d1.color="Brown";
		d1.age=7;
		d1.cost=7000;
		d1.breed="Gr";
		d1.display();

	}

}
