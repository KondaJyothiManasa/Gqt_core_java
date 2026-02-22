package com.Gqt.gqtcorejava.Inheritence;

class Animal3 {
    void drink() {
        System.out.println("Animal is drinking water");
    }

    void eat() {
        System.out.println("Animal is eating");
    }

    void soundd() {
        System.out.println("Animal is making sound");
    }
}

class Tiger3 extends Animal3 {
    @Override
    void eat() {
        System.out.println("Tiger is eating");
    }

    void Flesh() {
        System.out.println("Tiger is eating flesh");
    }
}

class Elephant3 extends Animal3 {
    @Override
    void eat() {
        System.out.println("Elephant is eating");
    }

    void Sugarcane() {
        System.out.println("Elephant is eating sugarcane");
    }
}

class Monkey3 extends Animal3 {
    @Override
    void eat() {
        System.out.println("Monkey is eating");
    }

    void Banana() {
        System.out.println("Monkey is eating banana");
    }
}
class Forest {
	void work(Animal3 ref3) {
	 ref3.drink();
    ref3.eat();      
    ref3.soundd();
}
public class InCode8 {
    public static void main(String[] args) {

        Animal2 ref3;

        Tiger2 t = new Tiger2();
        Elephant2 e = new Elephant2();
        Monkey2 m = new Monkey2();

        System.out.println("--------- Tiger ------------");
        ref3 = t;
        t.Flesh();       

        System.out.println("------------ Elephant -----------");
        ref3 = e;
       
        e.Sugarcane();

        System.out.println("---------- Monkey --------------");
        ref3 = m;
        
        m.Banana();
    }
}

}
