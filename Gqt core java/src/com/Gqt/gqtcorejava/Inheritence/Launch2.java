package com.Gqt.gqtcorejava.Inheritence;
class Brain {
	String iQ;
	double height;
	public Brain(String iQ, double heiht) {
		super();
		this.iQ = iQ;
		this.height = height;
	}
public String getIQ() {
	return iQ;
}
public double getheight() {
	return height;
}
}
class Heart {
	int beats;
	int Values;
	public Heart(int Beats, int Values) {
		super();
		this.beats = Beats;
		this.Values = Values;
	}
	public String getBeats() {
		return beats;
	}
	public int getCost() {
		return cost;
	}
}
class Human {
	Brain os = new OS("XYZ", 7.8);
	Heart
	void hasCharger(Charger c) {
		System.out.println(c.getCompany());
		System.out.println(c.getCost());
	}
}
class Mobile1 {
	
}
class Book {
	
}
class Student extends Human {
	void hasMobile(Mobile m) {
		
	}
	void hasBook(Book b) {
		
	}
}
public class Launch2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Mobile mobile = new Mobile();
		Charger charger = new Charger("Apple", 4000);
		System.out.println("OS Details : ");
		System.out.println(mobile.os.getName());
		System.out.println(mobile.os.getVersion());
		System.out.println("------------------");
		System.out.println("Charger Details : ");
		mobile.hasCharger(charger);
		mobile = null;
		System.out.println("--------------------");
		System.out.println("Charger Details : ");
		System.out.println(charger.getCompany());
		System.out.println(charger.getCost());

	}

}
