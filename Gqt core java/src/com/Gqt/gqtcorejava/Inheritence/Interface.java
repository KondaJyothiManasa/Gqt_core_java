package com.Gqt.gqtcorejava.Inheritence;
interface Calculator{
	public static final int a = 200;
	public abstract void add();
	default void sub() {
		System.out.println("Sub method");
		}
	static void mul() {
		System.out.println("Mul Method");
	}
}
class ChildCalcy1 implements Calculator{
	@Override
	public void add() {
		System.out.println("Add from ChildCalcy1");
	}
}
class ChildCalcy2 implements Calculator{
	@Override
	public void add() {
		System.out.println("Add from ChildCalcy2");
	}
}
class ChildCalcy3 implements Calculator{
	@Override
	public void add() {
		System.out.println("Add from ChildCalcy3");
	}
}
/*class TestCalcy{
void add();//error : any method inside a class by default will be default method
void sub();//error : any method inside a class by default will be default method
void mul();//error : any method inside a class by default will be default method
void div();//error : any method inside a class by default will be default method
}*/
interface Calculator1{
	void add();//any method inside a class by default will be default public abstract
	void sub();//any method inside a class by default will be default public abstract
	void mul();//any method inside a class by default will be default public abstract
	void div();//any method inside a class by default will be default public abstract
}
interface Calculator2{
	void add1();//any method inside a class by default will be default public abstract
	void sub1();//any method inside a class by default will be default public abstract
	void mul1();//any method inside a class by default will be default public abstract
	void div1();//any method inside a class by default will be default public abstract
}

class ChildCalcy4 implements Calculator1,Calculator2{
	@Override
	public void sub() {
		System.out.println("Hi From sub of Calculator1");
	}
	@Override
	public void mul() {
		System.out.println("Hi from mul of Calculator1");
		
	}
	@Override
	public void div() {
		System.out.println("Hi from div of Calculator1");
		
	}
	@Override
	public void add() {
		System.out.println("Hi from add of Calculator1");
		
	}
	@Override
	public void sub1() {
		System.out.println("Hi from sub of Calculator2");
		
	}
	@Override
	public void mul1() {
		System.out.println("Hi from mul of Calculator2");
		
	}
	@Override
	public void div1() {
		System.out.println("Hi from div of Calculator2");
	}
	@Override
	public void add1() {
		System.out.println("Hi from add of Calculator2");
		
	}
}
interface Calculator3{
	void add();//any method inside a class by default will be default public abstract
	void sub();//any method inside a class by default will be default public abstract
}
/*interface Calculator4 implements Calculator3{
	void add();//any method inside a class by default will be default public abstract
	void sub();//any method inside a class by default will be default public abstract
}*/
interface Calculator5 extends Calculator3{
	void add1();//any method inside a class by default will be default public abstract
	void sub1();//any method inside a class by default will be default public abstract
}
interface Calculator6{
	
}
class Calculator7{
	
}
interface Calculator8{
	void add();
}
class ChildCalcy extends Calculator7 implements Calculator8{
	@Override
	public void add() {
		System.out.println("Hi from add of Calculator8 child");
	}
}
abstract class ChildCalcy5 implements Calculator3{
	@Override
	public void add() {
		System.out.println("Hi from add of Calculator3 child");
	}
}
interface Calculator9{
	public static final int a = 200;
	public abstract void add1();
	public abstract void add2();
	public abstract void add3();
	public abstract void add4();
	default void sub1() {
		System.out.println("Sub Method");
	}
	default void sub2() {
		System.out.println("Sub Method");
	}
	default void sub3() {
		System.out.println("Sub Method");
	}
	static void mul1() {
		System.out.println("Mul Method");
	}
	static void mul2() {
		System.out.println("Mul Method");
	}
	static void mul3() {
		System.out.println("Mul Method");
	}
	
	}
@FunctionalInterface
interface Calculator10{
	void add();
	default void sub1() {
		System.out.println("Sub Method");
	}
	default void sub2() {
		System.out.println("Sub Method");
	}
	default void sub3() {
		System.out.println("Sub Method");
	}
	static void mul1() {
		System.out.println("Mul Method");
	}
	static void mul2() {
		System.out.println("Mul Method");
	}
	static void mul3() {
		System.out.println("Mul Method");
	}
}
public class Interface {

	public static void main(String[] args) {
		Calculator1 c;
		//Calculator c1 = new Calculator1();
		Calculator1 c2 = new Calculator1() {

			@Override
			public void sub() {
				System.out.println("Hi from sub of Calculator1");
				
			}

			@Override
			public void mul() {
				System.out.println("Hi from mul of Calculator1");
			}

			@Override
			public void div() {
				System.out.println("Hi from div of Calculator1");
				
			}
			@Override
			public void add() {
				System.out.println("Hi from add of Calculator1");
				
			}
			
		};
		System.out.println(c2);
	}

}