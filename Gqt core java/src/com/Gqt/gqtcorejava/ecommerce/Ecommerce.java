package com.Gqt.gqtcorejava.ecommerce;
import java.util.Scanner;

public class Ecommerce {

    // Cart
    static String[] cartItems = new String[200];
    static double[] cartPrices = new double[200];
    static int cartCount = 0;

    // ANSI Colors
    static final String RESET = "\u001B[0m";
    static final String BLUE = "\u001B[34m";
    static final String GREEN = "\u001B[32m";
    static final String YELLOW = "\u001B[33m";
    static final String PURPLE = "\u001B[35m";
    static final String CYAN = "\u001B[36m";
    static final String RED = "\u001B[31m";

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        while (true) {
            System.out.println(GREEN + "\n========= E-COMMERCE APPLICATION =========" + RESET);
            System.out.println("1. Electronics");
            System.out.println("2. Fashion");
            System.out.println("3. Home Decor");
            System.out.println("4. Household");
            System.out.println("5. Stationery");
            System.out.println("6. View Cart & Checkout");
            System.out.println("7. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1: electronics(); break;
                case 2: fashion(); break;
                case 3: homeDecor(); break;
                case 4: household(); break;
                case 5: stationery(); break;
                case 6: checkout(); break;
                case 7:
                    System.out.println(GREEN + "Thank you for shopping with us!" + RESET);
                    return;
                default:
                    System.out.println(RED + "Invalid choice!" + RESET);
            }
        }
    }

    // ================= ELECTRONICS =================
    static void electronics() {
        System.out.println(BLUE + "\n--- ELECTRONICS ---" + RESET);
        System.out.println("1. Mobiles");
        System.out.println("2. Laptops");
        System.out.println("3. Headphones");
        System.out.println("4. Power Banks");
        System.out.print("Choose sub-category: ");

        int ch = sc.nextInt();

        switch (ch) {
            case 1:
                String[] name = {
                        "Samsung S23 Ultra","Samsung S24 Ultra","iPhone 14","iPhone 15",
                        "OnePlus 11","OnePlus 12","Vivo X90","Oppo Reno 10",
                        "Realme GT Neo 3","Pixel 7"
                };
                String[] company = {
                        "Samsung","Samsung","Apple","Apple","OnePlus",
                        "OnePlus","Vivo","Oppo","Realme","Google"
                };
                int[] ram = {12,12,6,8,8,12,8,8,12,8};
                int[] rom = {256,512,128,256,128,256,256,128,256,128};
                String[] color = {
                        "Black","Green","White","Black","Blue",
                        "Black","Red","Gold","Silver","Grey"
                };
                double[] price = {
                        124999,139999,69999,79999,61999,
                        64999,59999,32999,35999,44999
                };
                displayProducts(name, company, ram, rom, color, price, BLUE);
                break;
            default:
                System.out.println(RED + "Invalid sub-category!" + RESET);
        }
    }

    // ================= FASHION =================
    static void fashion() {
        System.out.println(PURPLE + "\n--- FASHION (Shirts) ---" + RESET);

        String[] name = {
                "Formal Shirt","Casual Shirt","Denim Shirt","Linen Shirt","Slim Fit Shirt",
                "Checked Shirt","Printed Shirt","Cotton Shirt","Party Shirt","Office Shirt"
        };
        String[] company = {
                "Peter England","Levis","Roadster","Allen Solly","Van Heusen",
                "US Polo","HRX","Arrow","Zara","H&M"
        };
        int[] ram = {0,0,0,0,0,0,0,0,0,0};
        int[] rom = {0,0,0,0,0,0,0,0,0,0};
        String[] color = {
                "White","Blue","Black","Grey","Navy",
                "Red","Green","Brown","Yellow","Maroon"
        };
        double[] price = {
                1499,1299,1799,1999,1899,
                1599,1699,1399,2199,1899
        };
        displayProducts(name, company, ram, rom, color, price, PURPLE);
    }

    // ================= HOME DECOR =================
    static void homeDecor() {
        System.out.println(YELLOW + "\n--- HOME DECOR ---" + RESET);

        String[] name = {
                "Wall Clock","Table Lamp","Photo Frame","Show Piece","Flower Vase",
                "Mirror","Cushion Cover","Curtains","Wall Painting","LED Lamp"
        };
        String[] company = {
                "HomeCentre","IKEA","Amazon","Flipkart","Urban Ladder",
                "Pepperfry","Spaces","DDecor","Art Street","Syska"
        };
        int[] ram = new int[10];
        int[] rom = new int[10];
        String[] color = {
                "Black","White","Brown","Golden","Transparent",
                "Silver","Blue","Maroon","Multi","Warm White"
        };
        double[] price = {
                999,1599,799,1299,699,
                2499,899,1999,1799,499
        };
        displayProducts(name, company, ram, rom, color, price, YELLOW);
    }

    // ================= HOUSEHOLD =================
    static void household() {
        System.out.println(CYAN + "\n--- HOUSEHOLD ---" + RESET);

        String[] name = {
                "Rice 5kg","Wheat Flour","Cooking Oil","Sugar","Salt",
                "Soap","Detergent","Dish Wash","Toothpaste","Hand Wash"
        };
        String[] company = {
                "India Gate","Aashirvaad","Fortune","Tata","Tata",
                "Lux","Surf Excel","Vim","Colgate","Dettol"
        };
        int[] ram = new int[10];
        int[] rom = new int[10];
        String[] color = {
                "White","Brown","Yellow","White","White",
                "Pink","Blue","Green","Red","Transparent"
        };
        double[] price = {
                399,289,749,59,25,
                45,199,89,99,75
        };
        displayProducts(name, company, ram, rom, color, price, CYAN);
    }

    // ================= STATIONERY =================
    static void stationery() {
        System.out.println(YELLOW + "\n--- STATIONERY ---" + RESET);

        String[] name = {
                "Notebook","Pen","Pencil","Eraser","Sharpener",
                "Marker","File","School Bag","Calculator","Stapler"
        };
        String[] company = {
                "Classmate","Reynolds","Apsara","Nataraj","Camlin",
                "Camlin","Solo","Skybags","Casio","Kangaro"
        };
        int[] ram = new int[10];
        int[] rom = new int[10];
        String[] color = {
                "Blue","Black","Grey","White","Blue",
                "Red","Green","Black","Grey","Silver"
        };
        double[] price = {
                60,20,10,5,10,
                40,120,1599,899,199
        };
        displayProducts(name, company, ram, rom, color, price, YELLOW);
    }

    // ================= DISPLAY & ADD TO CART =================
    static void displayProducts(String[] name, String[] company, int[] ram, int[] rom,
                                String[] color, double[] price, String clr) {

        System.out.println(clr);
        System.out.println("ID  NAME              COMPANY        COLOR     PRICE");
        System.out.println("-----------------------------------------------------");

        for (int i = 0; i < 10; i++) {
            System.out.println((i+1) + "   " + name[i] + "   " +
                    company[i] + "   " + color[i] + "   ₹" + price[i]);
        }
        System.out.println(RESET);

        System.out.print("Select product ID to add to cart (0 to cancel): ");
        int ch = sc.nextInt();

        if (ch > 0 && ch <= 10) {
            cartItems[cartCount] = name[ch-1];
            cartPrices[cartCount] = price[ch-1];
            cartCount++;
            System.out.println(GREEN + "Item added to cart!" + RESET);
        }
    }

    // ================= CHECKOUT =================
    static void checkout() {
        if (cartCount == 0) {
            System.out.println(RED + "Cart is empty!" + RESET);
            return;
        }

        double total = 0;
        System.out.println(GREEN + "\n========== BILL ==========" + RESET);
        for (int i = 0; i < cartCount; i++) {
            System.out.println((i+1) + ". " + cartItems[i] + " - ₹" + cartPrices[i]);
            total += cartPrices[i];
        }
        System.out.println("---------------------------");
        System.out.println("TOTAL: ₹" + total);

        System.out.println("\n1. Net Banking\n2. UPI");
        System.out.print("Choose payment: ");
        int pay = sc.nextInt();

        if (pay == 1) {
            System.out.print("Enter Account No: ");
            sc.nextLong();
            System.out.print("Enter IFSC: ");
            sc.next();
        } else {
            System.out.print("Enter UPI ID: ");
            sc.next();
        }

        System.out.println(GREEN + "\nPayment Successful!");
        System.out.println("Order Placed Successfully 🎉" + RESET);
        cartCount = 0;
    }
}
