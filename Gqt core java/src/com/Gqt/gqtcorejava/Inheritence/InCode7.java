package com.Gqt.gqtcorejava.Inheritence;

class Animal2 {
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

class Tiger2 extends Animal2 {
    @Override
    void eat() {
        System.out.println("Tiger is eating");
    }

    void Flesh() {
        System.out.println("Tiger is eating flesh");
    }
}

class Elephant2 extends Animal2 {
    @Override
    void eat() {
        System.out.println("Elephant is eating");
    }

    void Sugarcane() {
        System.out.println("Elephant is eating sugarcane");
    }
}

class Monkey2 extends Animal2 {
    @Override
    void eat() {
        System.out.println("Monkey is eating");
    }

    void Banana() {
        System.out.println("Monkey is eating banana");
    }
}

public class InCode7 {
    public static void main(String[] args) {

        Animal2 ref2;

        Tiger2 t = new Tiger2();
        Elephant2 e = new Elephant2();
        Monkey2 m = new Monkey2();

        System.out.println("--------- Tiger ------------");
        ref2 = t;
        ref2.drink();
        ref2.eat();      
        ref2.soundd();
        t.Flesh();       

        System.out.println("------------ Elephant -----------");
        ref2 = e;
        ref2.drink();
        ref2.eat();
        ref2.soundd();
        e.Sugarcane();

        System.out.println("---------- Monkey --------------");
        ref2 = m;
        ref2.drink();
        ref2.eat();
        ref2.soundd();
        m.Banana();
    }
}
