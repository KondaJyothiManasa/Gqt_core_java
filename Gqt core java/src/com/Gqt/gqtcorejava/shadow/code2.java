package com.Gqt.gqtcorejava.shadow;

class Dog4{
	private String name;
	private String color;
	private String breed;
	private int age;
	private int cost;
	
	//specific getters
	void setName(String name) {
		this.name=name; 
	}
	void setColor(String color) {
		this.color=color;
	}
	void setBreed(String breed) {
		this.breed=breed;
	}
	void setAge(int age) {
		this.age=age;
	}
	void setCost(int cost) {
		this.cost=age;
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
	
public class code2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Dog4 d4=new Dog4();
		d4.setName("Bruno");
		d4.setColor("brown");
		d4.setBreed("GR");
		System.out.println(d4.getName());
		System.out.println(d4.getColor());
	}
}