import java.util.Scanner;

public class App {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("==========================================");
        System.out.println("       CODEXA - THINK. SOLVE. LEARN.");
        System.out.println("==========================================");

        System.out.println("Total questions: "
                + QuestionBank.getTotalQuestions());

        boolean running = true;

        while (running) {

            System.out.println("\n========== MAIN MENU ==========");
            System.out.println("1. Register");
            System.out.println("2. Login");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");

            String choice = scanner.nextLine().trim();

            switch (choice) {

                case "1":

                    System.out.println("\n========== REGISTRATION ==========");

                    System.out.print("Enter your name: ");
                    String name = scanner.nextLine().trim();

                    System.out.print("Choose a username: ");
                    String username = scanner.nextLine().trim();

                    System.out.print("Create a password: ");
                    String password = scanner.nextLine();

                    if (name.isEmpty()
                            || !username.matches("[a-zA-Z0-9_]{3,20}")
                            || password.isEmpty()) {

                        System.out.println(
                                "Invalid details. Please try again."
                        );
                        break;
                    }

                    AuthManager.register(name, username, password);
                    break;

                case "2":

                    System.out.println("\n========== LOGIN ==========");

                    System.out.print("Enter username: ");
                    String loginUsername = scanner.nextLine().trim();

                    System.out.print("Enter password: ");
                    String loginPassword = scanner.nextLine();

                    int userId = AuthManager.login(
                            loginUsername, loginPassword
                    );

                    if (userId != -1) {

                        System.out.println("\nWelcome to CODEXA!");

                        Game game = new Game(scanner, userId);
                        game.start();
                    }

                    break;

                case "3":

                    System.out.println("\nThank you for playing CODEXA!");
                    running = false;
                    break;

                default:

                    System.out.println("Invalid choice. Try again.");
            }
        }

        scanner.close();
    }
}
