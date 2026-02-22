package com.Gqt.gqtcorejava.Inheritence;
class Plane {
	void takeOff() {
		System.out.println("plane Took Off");
	}
	void fly() {
		System.out.println("plane is flying");
	}
	void land() {
		System.out.println("plane is landing");
	}
}
class CargoPlane extends Plane {
	@Override 
	void fly() {
		System.out.println("Cargo plane is flying at lower heights");
	}
	void carryGoods() {
		System.out.println("Cargo plane carry Goods");
	}
}
class PassengerPlane extends Plane {
	@Override 
	void fly() {
		System.out.println("Passenger plane is flying at medium heights");
	}
	void carryPassenger() {
		System.out.println("Cargo plane carry Passengers");
	}
}
class FighterPlane extends Plane {
	@Override 
	void fly() {
		System.out.println("Fighter plane is flying at great heights");
	}
	void carryWeapons() {
		System.out.println("Cargo plane carry Weapons");
	}
}

public class InCode3 {
	public static void main(String[] args) {
		CargoPlane cp = new CargoPlane();
		PassengerPlane pp = new PassengerPlane();
		FighterPlane fp = new FighterPlane();
		
		System.out.println("------------Cargo plane -----------");
		cp.takeOff();
		cp.fly();
		cp.land();
		cp.carryGoods();
		System.out.println("----------------------------");
		System.out.println("---------Passenger plane ------------");
		pp.takeOff();
		pp.fly();
		pp.land();
		pp.carryPassenger();
		System.out.println("--------------------------");
		System.out.println("----------Fighter plane --------------");
		fp.takeOff();
		fp.fly();
		fp.land();
		fp.carryWeapons();
	}

}
