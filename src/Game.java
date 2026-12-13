import java.util.List;
import java.util.Scanner;

public class Game {

    private final Scanner scanner;
    private final int userId;

    private Player player;
    private String currentDifficulty = "Mixed";
    private boolean quitGame = false;

    public Game(Scanner scanner, int userId) {
        this.scanner = scanner;
        this.userId = userId;
    }

    public void start() {

        System.out.println("\n========== CODEXA ==========");

        String name = DatabaseManager.getUserName(userId);
        String username = DatabaseManager.getUsername(userId);

        if (name == null || username == null) {
            System.out.println("Could not load user account.");
            return;
        }

        int previousScore = DatabaseManager.getTotalScore(userId);

        player = new Player(userId, name, username, previousScore);

        System.out.println("\nWelcome to CODEXA, " + player.getName() + "!");
        System.out.println("Username: " + player.getUsername());
        System.out.println("Previous total score: " + previousScore);
        System.out.println("Your current total score: " + player.getScore());

        while (!quitGame) {

            System.out.println("\nChoose difficulty:");
            System.out.println("1. Easy");
            System.out.println("2. Medium");
            System.out.println("3. Hard");
            System.out.println("4. Quit Game");

            int choice = readChoice(1, 4);

            if (choice == 4) {
                quitGame = true;
                break;
            }

            if (choice == 1) {
                currentDifficulty = "Easy";
            } else if (choice == 2) {
                currentDifficulty = "Medium";
            } else {
                currentDifficulty = "Hard";
            }

            playRound(currentDifficulty);

            if (!quitGame) {
                System.out.print("\nPlay another round? (yes/no): ");
                String response = scanner.nextLine().trim();

                if (!response.equalsIgnoreCase("yes")) {
                    quitGame = true;
                }
            }
        }

        showFinalResult();
    }

    private void playRound(String difficulty) {

        List<Question> questions =
                QuestionBank.getQuestions(difficulty);

        if (questions.isEmpty()) {
            System.out.println("No questions found.");
            return;
        }

        if (questions.size() > 10) {
            questions = questions.subList(0, 10);
        }

        System.out.println("\nStarting " + difficulty + " round!");

        int questionNumber = 1;
        int roundScore = 0;

        for (Question q : questions) {

            System.out.println("\n--------------------------------");
            System.out.println("Question " + questionNumber);
            System.out.println("Topic: " + q.getTopic());
            System.out.println("Points: " + q.getPoints());
            System.out.println("\nPredict the output:\n");
            System.out.println(q.getCode());
            System.out.print("Your answer (or Q to quit): ");

            String userAnswer = scanner.nextLine().trim();

            if (userAnswer.equalsIgnoreCase("Q")) {
                quitGame = true;
                System.out.println("Round ended.");
                return;
            }

            if (userAnswer.equals(q.getAnswer().trim())) {
                System.out.println("Correct answer!");
                player.addScore(q.getPoints());
                roundScore += q.getPoints();
            } else {
                System.out.println("Incorrect answer!");
                System.out.println("Correct output: " + q.getAnswer());
            }

            System.out.println("Round score: " + roundScore);
            System.out.println("Total score: " + player.getScore());

            questionNumber++;
        }

        System.out.println("\nRound completed!");
        System.out.println("Questions attempted: " + questions.size());
        System.out.println("Round score: " + roundScore);
        System.out.println("Cumulative score: " + player.getScore());

        DatabaseManager.saveScore(
                player.getUserId(),
                roundScore,
                difficulty
        );
    }

    private int readChoice(int min, int max) {

        while (true) {

            System.out.print("Enter your choice: ");
            String input = scanner.nextLine().trim();

            try {
                int choice = Integer.parseInt(input);

                if (choice >= min && choice <= max) {
                    return choice;
                }

                System.out.println(
                        "Please choose a number between "
                        + min + " and " + max + ".");

            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }

    private void showFinalResult() {

        System.out.println("\n========== GAME OVER ==========");
        System.out.println("Player: " + player.getName());
        System.out.println("Username: " + player.getUsername());

        System.out.println(
                "Points earned this session: "
                + player.getSessionScore());

        System.out.println(
                "Final cumulative score: "
                + player.getScore());

        if (player.getScore() >= 300) {
            System.out.println("Excellent performance!");
        } else if (player.getScore() >= 100) {
            System.out.println("Good job! Keep practising.");
        } else {
            System.out.println("Keep learning and try again!");
        }

        System.out.println("\nThank you for playing CODEXA!");
        System.out.println("Exiting game...");
    }
}
