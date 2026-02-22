package com.Gqt.gqtcorejava.Inheritence;
class Animal1 {
	void drink() {
		System.out.println("Animal is drinking water");
	}
	void eat() {
		System.out.println("Animal is eating");
	}
	void soundd() {
		System.out.println("Animal is making sound");
	}
}
class Tiger1 extends Animal1 {
	@Override 
	void eat() {
		System.out.println("Tiger is eating");
	}
	void Flesh() {
		System.out.println("Tiger is eating flesh");
	}
}
class Elephant1 extends Animal1 {
	@Override 
	void eat() {
		System.out.println("Elephant is eating");
	}
	void Sugarcane() {
		System.out.println("Elephant is eating sugarcane");
	}
}
class Monkey1 extends Animal1 {
	@Override 
	void eat() {
		System.out.println("Monkey is eating");
	}
	void Banana() {
		System.out.println("Monkey is eating banana");
	}
}

public class InCode5 {
	public static void main(String[] args) {
		Tiger1 t = new Tiger1();
		Elephant1 e = new Elephant1();
		Monkey1 m = new Monkey1();
		System.out.println("---------Tiger ------------");
		t.drink();
		t.eat();
		t.soundd();
		t.Flesh();
		System.out.println("------------Elephant -----------");
		e.drink();
		e.eat();
		e.soundd();
		e.Sugarcane();
		System.out.println("----------------------------");
		System.out.println("--------------------------");
		System.out.println("----------Monkey --------------");
		m.drink();
		m.eat();
		m.soundd();
		m.Banana();
	}

}