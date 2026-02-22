package com.Gqt.gqtcorejava.Inheritence;
class Plane2 {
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
class CargoPlane2 extends Plane {
	@Override 
	void fly() {
		System.out.println("Cargo plane is flying at lower heights");
	}
	void carryGoods() {
		System.out.println("Cargo plane carry Goods");
	}
}
class PassengerPlane2 extends Plane {
	@Override 
	void fly() {
		System.out.println("Passenger plane is flying at medium heights");
	}
	void carryPassenger() {
		System.out.println("Passenger plane carry Passengers");
	}
}
class FighterPlane2 extends Plane {
	@Override 
	void fly() {
		System.out.println("Fighter plane is flying at great heights");
	}
	void carryWeapons() {
		System.out.println("Fighter plane carry Weapons");
	}
}
class Airport {
	void permit(Plane ref) {
		ref.takeOff();
		ref.fly();
		ref.land();
	}
}

public class InCode6 {
	public static void main(String[] args) {
		Plane ref;
		CargoPlane2 cp = new CargoPlane2();
		PassengerPlane2 pp = new PassengerPlane2();
		FighterPlane2 fp = new FighterPlane2();
		Airport airport = new Airport();
		System.out.println("------------Cargo plane -----------");
		airport.permit(cp);
		ref = cp;
		ref.takeOff();
		ref.fly();
		ref.land();
		cp.carryGoods();
		System.out.println("----------------------------");
		System.out.println("---------Passenger plane ------------");
		airport.permit(pp);
		ref = pp;
		ref.takeOff();
		ref.fly();
		ref.land();
		pp.carryPassenger();
		System.out.println("--------------------------");
		System.out.println("----------Fighter plane --------------");
		airport.permit(fp);
		ref = fp;
		ref.takeOff();
		ref.fly();
		ref.land();
		fp.carryWeapons();
	}

}





