package com.Gqt.gqtcorejava.shadow;

class Dog1{
	private String name;
	private String color;
	private String breed;
	private int age;
	private int cost;
	
	//specific getters
	void setName(String a) {
		name=a;
	}
	void setColor(String a) {
		color=a;
	}
	void setBreed(String a) {
		breed=a;
	}
	void setAge(int a) {
		age=a;
	}
	void setCost(int a) {
		cost=a;
	}
	
	//speicific setters
	String getName() {
		return name;
	}
	String getColor() {
		return color;
	}
	String getBreed() {
		return breed;
	}
	int getAge() {
		return age;
	}
	int getCost() {
		return cost;
	}
}
public class code4 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Dog1 d1=new Dog1();
		d1.setName("Bruno");
		d1.setColor("brown");
		d1.setBreed("GR");
		System.out.println(d1.getName());
		System.out.println(d1.getColor());
		
		


	}

}