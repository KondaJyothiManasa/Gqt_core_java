package com.Gqt.gqtcorejava.Exceptions;

import java.util.Scanner;

class UnderAgeException extends Exception {
    private static final long serialVersionUID = 1L;

    @Override
    public String getMessage() {
        return "Under Age Access Denied for minors (Age < 18)";
    }
}

class OverAgeException extends Exception {
    private static final long serialVersionUID = 1L;

    @Override
    public String getMessage() {
        return "Over Age Access Restricted for seniors (Age > 60)";
    }
}

class Person {
    private final int validMinAge = 18;
    private final int validMaxAge = 60;
    int enteredAge;

    void collectData() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your age: ");
        enteredAge = sc.nextInt();
    }

    void validateAge() throws UnderAgeException, OverAgeException {
        if (enteredAge >= validMinAge && enteredAge <= validMaxAge) {
            System.out.println("Valid Age! Access Granted.");
        } else if (enteredAge < validMinAge) {
            UnderAgeException uae = new UnderAgeException();
            System.out.println(uae.getMessage());
            throw uae;
        } else {
            OverAgeException oae = new OverAgeException();
            System.out.println(oae.getMessage());
            throw oae;
        }
    }
}

class RTOSystem {
    void personCheck(Person p) {
        try {
            p.collectData();
            p.validateAge();
        } catch (UnderAgeException | OverAgeException e) {
            try {
                p.collectData();
                p.validateAge();
            } catch (UnderAgeException | OverAgeException e1) {
                try {
                    p.collectData();
                    p.validateAge();
                } catch (UnderAgeException | OverAgeException e2) {
                    System.out.println("Invalid Age after 3 attempts. Access Blocked!");
                    System.exit(0);
                }
            }
        }
    }
}

public class Launch10 {
    public static void main(String[] args) {
        Person p = new Person();
        RTOSystem system = new RTOSystem();
        system.personCheck(p);
        System.out.println("Welcome to the system!");
    }
}