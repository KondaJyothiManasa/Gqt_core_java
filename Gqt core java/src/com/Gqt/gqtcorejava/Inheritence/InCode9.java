package com.Gqt.gqtcorejava.Inheritence;
abstract class Planes{
	abstract void takeOff();
	abstract void fly();
	void land() {
		System.out.println("Plane is landing");
	}
}
 class CargoPlane3 extends Planes{
	 @Override
	 void takeOff() {
		 System.out.println("Cargo Plane took off");
	 }
	 @Override
	 void fly() {
		 System.out.println("CargoPlane is flying at lower heights");
	 }
	void carryGoods() {
		System.out.println("Cargo Plane carry the goods");
	}
}
abstract class CargoPlane6 extends Planes{
	void carryGoods1() {
		System.out.println("Cargo Plane carry the goods");
	}
}
class PassengerPlane3 extends Planes{
	@Override
	void takeOff() {
		System.out.println("Passenger plane took off");
		
	}
	@Override
	void fly() {
		System.out.println("Passenger plane is flying at medium heights");
	}
	void carryPassengers() {
		System.out.println("Passenger Plane carry the Passengers");
	}
	
	
}
class FighterPlane3 extends Planes{
	@Override
	void takeOff() {
		System.out.println("Fighter plane took off");
		
	}
	@Override
	void fly() {
		System.out.println("Fighter plane is flying at great heights");
	}
	void carryWeapons() {
		System.out.println("Fighter Plane carry the Weapons");
	}

}
class Airport3{
	void permit(CargoPlane3 c3) {
		c3.takeOff();
		c3.fly();
		c3.land();
	}

	public void permit(PassengerPlane3 p3) {
		// TODO Auto-generated method stub
		
	}

	public void permit(FighterPlane3 f3) {
		// TODO Auto-generated method stub
		
	}
}

public class InCode9 {
	public static void main(String[] args) {
		Plane refPlane = new Plane() {
			@Override
			void takeOff() {
				System.out.println("Plane Took off");
			}
			@Override
			void fly() {
				System.out.println("Plane is flying");
			}
		};
	System.out.println(refPlane);
	refPlane.takeOff();
	refPlane.fly();
	refPlane.land();
	System.out.println("++++++++++++++++++++++++++++++++++");
	/*Plane refPlane2 = refPlane;
	System.out.println(refPlane2);
	refPlane2.takeOff();
	refPlane2.fly();
	refPlane2.land();
	System.out.println("++++++++++++++++++++++++++++++++++");*/
	CargoPlane3 c3 = new CargoPlane3();
	PassengerPlane3 p3 = new PassengerPlane3();
	FighterPlane3 f3 = new FighterPlane3();
	Airport3 airport3=new Airport3();
	System.out.println("-------Cargo Plane----------");
	airport3.permit(c3);
	c3.carryGoods();
	System.out.println("-------Passenger Plane----------");
	airport3.permit(p3);
	p3.carryPassengers();
	System.out.println("-------Fighter Plane----------");
	airport3.permit(f3);
	f3.carryWeapons();
	}
}