package com.Gqt.gqtcorejava.Inheritence;
class Plane1 {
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
class CargoPlane1 extends Plane {
	@Override 
	void fly() {
		System.out.println("Cargo plane is flying at lower heights");
	}
	void carryGoods() {
		System.out.println("Cargo plane carry Goods");
	}
}
class PassengerPlane1 extends Plane {
	@Override 
	void fly() {
		System.out.println("Passenger plane is flying at medium heights");
	}
	void carryPassenger() {
		System.out.println("Cargo plane carry Passengers");
	}
}
class FighterPlane1 extends Plane {
	@Override 
	void fly() {
		System.out.println("Fighter plane is flying at great heights");
	}
	void carryWeapons() {
		System.out.println("Cargo plane carry Weapons");
	}
}

public class InCode4 {
	public static void main(String[] args) {
		Plane ref;
		CargoPlane1 cp = new CargoPlane1();
		PassengerPlane1 pp = new PassengerPlane1();
		FighterPlane1 fp = new FighterPlane1();
		System.out.println("------------Cargo plane -----------");
		ref = cp;
		ref.takeOff();
		ref.fly();
		ref.land();
		cp.carryGoods();
		System.out.println("----------------------------");
		System.out.println("---------Passenger plane ------------");
		ref = pp;
		ref.takeOff();
		ref.fly();
		ref.land();
		pp.carryPassenger();
		System.out.println("--------------------------");
		System.out.println("----------Fighter plane --------------");
		ref = fp;
		ref.takeOff();
		ref.fly();
		ref.land();
		fp.carryWeapons();
	}

}



