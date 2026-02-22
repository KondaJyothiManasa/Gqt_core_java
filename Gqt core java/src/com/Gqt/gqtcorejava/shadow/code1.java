package com.Gqt.gqtcorejava.shadow;
class Dog{
	private String name;
	private String color;
	private String breed;
	private int age;
	private int cost;
	
	void setData2(String name,String color,String breed,int age,int cost) {
		this.name=name; //without this shadowing pblm occurs
		this.color=color;
		this.breed=breed;
		this.age=age;
		this.cost=cost;
	}
	void getData(){
		System.out.println(name);
		System.out.println(color);
		System.out.println(breed);
		System.out.println(age);
		System.out.println(cost);

	}
}
public class code1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Dog d=new Dog();
		d.getData();
		System.out.println("-------------");
		d.setData2("Rocky","Blue","GR",7,5000);
		d.getData();
		

	}

}