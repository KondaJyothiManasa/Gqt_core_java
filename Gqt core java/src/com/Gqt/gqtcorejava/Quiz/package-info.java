import java.util.Scanner;

public class Quiz {

    static boolean audiencePollUsed = false;
    static boolean fiftyFiftyUsed = false;

    static final String GREEN = "\u001B[32m";
    static final String RED = "\u001B[31m";
    static final String YELLOW = "\u001B[33m";
    static final String BLUE = "\u001B[34m";
    static final String RESET = "\u001B[0m";

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String[] questions = {
                "Size of int in Java?",
                "Which keyword is used to inherit a class?",
                "Which method is JVM entry point?",
                "Which operator is used for object creation?",
                "Default value of boolean?",
                "Which package contains Scanner?",
                "Which loop executes at least once?",
                "Which keyword stops loop?",
                "Which concept supports multiple forms?",
                "Java is ___ language?"
        };

        String[][] options = {
                {"2 bytes", "4 bytes", "8 bytes", "Depends on OS"},
                {"this", "super", "extends", "implements"},
                {"start()", "main()", "run()", "init()"},
                {"new", "create", "malloc", "alloc"},
                {"true", "false", "0", "null"},
                {"java.io", "java.util", "java.lang", "java.net"},
                {"for", "while", "do-while", "if"},
                {"break", "stop", "exit", "continue"},
                {"Encapsulation", "Inheritance", "Polymorphism", "Abstraction"},
                {"Compiled", "Interpreted", "Both", "None"}
        };

        int[] answers = {2, 3, 2, 1, 2, 2, 3, 1, 3, 3};
        int[] rewards = {1000, 2000, 5000, 10000, 20000, 40000, 80000, 160000, 320000, 1000000};

        System.out.println(GREEN + "🎮 WELCOME TO THE QUIZ GAME 🎮" + RESET);
        System.out.println("--------------------------------");

        for (int i = 0; i < 10; i++) {

            System.out.println("\nLEVEL " + (i + 1));
            System.out.println("Reward: ₹" + rewards[i]);
            System.out.println("Q" + (i + 1) + ". " + questions[i]);

            for (int j = 0; j < 4; j++) {
                System.out.println((j + 1) + ". " + options[i][j]);
            }

            System.out.println("5. Lifeline");

            System.out.print("Choose option: ");
            int choice = sc.nextInt();

            // LIFELINE OPTION
            if (choice == 5) {

                if (i == 9) {
                    System.out.println(RED +
                            "❌ Lifelines not allowed in final question!" +
                            RESET);
                    i--;
                    continue;
                }

                if (audiencePollUsed && fiftyFiftyUsed) {
                    System.out.println(RED +
                            "❌ No lifelines left!" +
                            RESET);
                    i--;
                    continue;
                }

                System.out.println("Choose Lifeline:");
                if (!audiencePollUsed)
                    System.out.println(YELLOW + "1. Audience Poll" + RESET);
                if (!fiftyFiftyUsed)
                    System.out.println(BLUE + "2. 50-50" + RESET);

                int life = sc.nextInt();

                // AUDIENCE POLL
                if (life == 1 && !audiencePollUsed) {
                    audiencePollUsed = true;
                    System.out.println(YELLOW +
                            "📊 Audience Poll suggests option: " + answers[i] +
                            RESET);
                }
                // 50-50
                else if (life == 2 && !fiftyFiftyUsed) {
                    fiftyFiftyUsed = true;
                    System.out.println(BLUE +
                            "✂ 50-50 Remaining Options:" +
                            RESET);
                    System.out.println(BLUE +
                            answers[i] + ". " + options[i][answers[i] - 1] +
                            RESET);
                    System.out.println(BLUE +
                            ((answers[i] % 4) + 1) + ". " +
                            options[i][(answers[i] % 4)] +
                            RESET);
                } else {
                    System.out.println(RED + "Invalid lifeline!" + RESET);
                }

                i--;
                continue;
            }

            // ANSWER CHECK
            if (choice == answers[i]) {
                System.out.println(GREEN +
                        "✔ Correct Answer!\nYou won ₹" + rewards[i] +
                        RESET);
            } else {
                System.out.println(RED +
                        "✖ Wrong Answer!\nGame Over!\nYou won ₹" +
                        (i == 0 ? 0 : rewards[i - 1]) +
                        RESET);
                break;
            }

            // FINAL WIN
            if (i == 9) {
                System.out.println(GREEN +
                        "\n🎉 CONGRATULATIONS 🎉\nYou won ₹1,000,000" +
                        RESET);
            }
        }

        sc.close();
    }
}
