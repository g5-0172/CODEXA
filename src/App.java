 import java.util.Scanner;

public class App {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("\n======================================");
        System.out.println("              CODEXA");
        System.out.println("         THINK. SOLVE. LEARN.");
        System.out.println("======================================");

        System.out.println("Total Questions: " + QuestionBank.getTotalQuestions());

        boolean running = true;

        while (running) {

            System.out.println("\n========== MAIN MENU ==========");
            System.out.println("1. Register");
            System.out.println("2. Login");
            System.out.println("3. Exit");

            System.out.print("Enter your choice: ");
            String choice = scanner.nextLine();

            switch (choice) {

                case "1":
                    registerUser(scanner);
                    break;

                case "2":
                    loginUser(scanner);
                    break;

                case "3":
                    System.out.println("\nThank you for playing CODEXA!");
                    System.out.println("Keep thinking. Keep learning!");
                    running = false;
                    break;

                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }

        scanner.close();
    }

    // REGISTER
    private static void registerUser(Scanner scanner) {

        System.out.println("\n========== REGISTER ==========");

        System.out.print("Enter your name: ");
        String name = scanner.nextLine();

        System.out.print("Create a username: ");
        String username = scanner.nextLine();

        System.out.print("Create a password: ");
        String password = scanner.nextLine();

        AuthManager.register(name, username, password);
    }

    // LOGIN
    private static void loginUser(Scanner scanner) {

        System.out.println("\n========== LOGIN ==========");

        System.out.print("Enter your username: ");
        String username = scanner.nextLine();

        System.out.print("Enter your password: ");
        String password = scanner.nextLine();

        int userId = AuthManager.login(username, password);

        if (userId != -1) {

            Game game = new Game(scanner, userId);
            game.start();

        }
    }
}
