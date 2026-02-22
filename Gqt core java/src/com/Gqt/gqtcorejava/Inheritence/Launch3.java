package com.Gqt.gqtcorejava.Inheritence;
import java.util.Scanner;
abstract class Shape {

	Scanner sc = new Scanner(System.in);

	abstract void collect();

	abstract void calculate();

	abstract void display();

}

class Geometry{

	void display(Shape s)

	{

		s.collect();

		s.calculate();;

		s.display();

	}

}

class Circle extends Shape{

	double r,a;

	void collect() {

		r=sc.nextDouble();	

	}

	void calculate() {

		a=3.14*r*r;

	}

	void display() {

		System.out.println("area : "+a);

	}

}

class Square extends Shape{

	double s,a;

	void collect() {

		s=sc.nextDouble();	

	}

	void calculate() {

		a=s*s;

	}

	void display() {

		System.out.println("area : "+a);

	}

}

class Rectangle extends Shape{

	double l,b,a;

	void collect() {

		l=sc.nextDouble();	

		b=sc.nextDouble();

	}

	void calculate() {

		a=l*b;

	}

	void display() {

		System.out.println("area : "+a);

	}

}

public class Launch3 {


	public static void main(String[] args) {

		// TODO Auto-generated method stub

		System.out.println("Circle............");

		Circle c = new Circle();

		c.collect();

		c.calculate();

		c.display();

		System.out.println("........................");

		System.out.println("Rectangle.........");

		Rectangle r  = new Rectangle();

		r.collect();

		r.calculate();

		r.display();

		System.out.println("........................");

		System.out.println("Square............");

		Square s = new Square();

		s.collect();

	    s.calculate();

		s.display();

		System.out.println("........................");	

	}


}