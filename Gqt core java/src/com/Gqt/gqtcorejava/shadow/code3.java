package com.Gqt.gqtcorejava.shadow;

class Dog2{
	private String name;
	private String color;
	private String breed;
	private int age;
	private int cost;
	
	void setData1() {
		name="Jimmy";
		color="brown";
		breed="GR";
		age=7;
		cost=7000;
	}
	void setData2(String a,String b,String c,int d,int e) {
		name="a";
		color="b";
		breed="c";
		age=d;
		cost=e;
	}
	void getData(){
		System.out.println(name);
		System.out.println(color);
		System.out.println(breed);
		System.out.println(age);
		System.out.println(cost);

	}
}
public class code3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Dog2 d=new Dog2();
		d.getData();
		d.setData1();
		d.getData();
		System.out.println("-------------");
		d.setData1();
		d.getData();
		
	}

}
