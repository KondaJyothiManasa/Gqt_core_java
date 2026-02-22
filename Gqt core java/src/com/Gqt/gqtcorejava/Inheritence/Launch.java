package com.Gqt.gqtcorejava.Inheritence;
class OS {
	String name;
	double version;
	public OS(String name, double version) {
		super();
		this.name = name;
		this.version = version;
	}
public String getName() {
	return name;
}
public double getVersion() {
	return version;
}
}
class Charger {
	String company;
	int cost;
	public Charger(String company, int cost) {
		super();
		this.company = company;
		this.cost = cost;
	}
	public String getCompany() {
		return company;
	}
	public int getCost() {
		return cost;
	}
}
class Mobile {
	OS os = new OS("XYZ", 7.8);
	void hasCharger(Charger c) {
		System.out.println(c.getCompany());
		System.out.println(c.getCost());
	}
}
public class Launch {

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
