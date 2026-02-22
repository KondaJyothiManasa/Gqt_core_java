package com.Gqt.gqtcorejava.constructors;

class Tiger{
	private String name;
	private String color;
	private String country;
	private int age;
	
	//zero
	public Tiger() {
		super();
		this.name="Ramu";
		this.color="Yellow";
		this.country="Japan";
		this.age=7;
		System.out.println(name);
		System.out.println(color);
		System.out.println(country);
		System.out.println(age);
		System.out.println("--------------");
	}
	
	//one
	
	public Tiger(String name) {
		this();
		this.name=name;
		System.out.println(name);
		System.out.println(color);
		System.out.println(country);
		System.out.println(age);
		System.out.println("--------------");
	}
	
	//two
	
	public Tiger(String name,String color) {
		this("Bhageera");
		this.name=name;
		this.color=color;
		System.out.println(name);
		System.out.println(color);
		System.out.println(country);
		System.out.println(age);
		System.out.println("--------------");
	}
	
	//three
	
	public Tiger(String name,String color,String country) {
		this("Sugreeva","Black");
		this.name=name;
		this.color=color;
		this.country=country;
		System.out.println(name);
		System.out.println(color);
		System.out.println(country);
		System.out.println(age);
		System.out.println("--------------");
	}
	
	//four
	
	public Tiger(String name,String color,String country,int age) {
		this("Bharatha","White","Korea");
		this.name=name;
		this.color=color;
		this.country=country;
		this.age=age;
		System.out.println(name);
		System.out.println(color);
		System.out.println(country);
		System.out.println(age);
		System.out.println("--------------");
	}
}
public class Constructor {

	public static void main(String[] args) {
		Tiger t1=new Tiger("Laxman","Orange","India",17);

	}

}
