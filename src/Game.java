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

        String name = DatabaseManager.getUserName(userId);
        String username = DatabaseManager.getUsername(userId);
        int previousScore = DatabaseManager.getTotalScore(userId);

        player = new Player(userId, name, username, previousScore);

        System.out.println("\n==================================");
        System.out.println("       WELCOME TO CODEXA!");
        System.out.println("==================================");
        System.out.println("Player: " + player.getName());
        System.out.println("Username: " + player.getUsername());
        System.out.println("Previous Score: " + previousScore);

        while (!quitGame) {

            System.out.println("\n========== GAME MENU ==========");
            System.out.println("1. Easy");
            System.out.println("2. Medium");
            System.out.println("3. Hard");
            System.out.println("4. Quit Game");
            System.out.println("===============================");

            int choice = readChoice(1, 4);

            switch (choice) {

                case 1:
                    currentDifficulty = "Easy";
                    playGame();
                    break;

                case 2:
                    currentDifficulty = "Medium";
                    playGame();
                    break;

                case 3:
                    currentDifficulty = "Hard";
                    playGame();
                    break;

                case 4:
                    quitGame = true;
                    break;
            }
        }

        displayScore();

        System.out.println("\nThank you for playing CODEXA!");
        System.out.println("Keep learning. Keep solving!");
    }

    private void playGame() {

        List<Question> questions =
                QuestionBank.getQuestions(currentDifficulty);

        if (questions.isEmpty()) {
            System.out.println("No questions found.");
            return;
        }

        if (questions.size() > 10) {
            questions = questions.subList(0, 10);
        }

        int roundScore = 0;
        int attempted = 0;

        boolean roundCompleted = true;

        System.out.println("\n==================================");
        System.out.println("          CODEXA GAME");
        System.out.println("==================================");
        System.out.println("Starting " + currentDifficulty + " round!");
        System.out.println("You have 10 questions.");

        for (Question question : questions) {

            System.out.println("\n--------------------------------");
            System.out.println("Topic: " + question.getTopic());
            System.out.println("Difficulty: " + question.getDifficulty());
            System.out.println("Points: " + question.getPoints());

            System.out.println("\nPredict the output:\n");
            System.out.println(question.getCode());

            System.out.print("\nEnter your answer (or Q to quit): ");

            String answer = scanner.nextLine().trim();

            if (answer.equalsIgnoreCase("Q")) {

                roundCompleted = false;
                break;
            }

            attempted++;

            if (answer.equalsIgnoreCase(question.getAnswer().trim())) {

                System.out.println(
                        "Correct answer! +" + question.getPoints() + " points"
                );

                roundScore += question.getPoints();

            } else {

                System.out.println("Incorrect answer!");
                System.out.println(
                        "Correct answer: " + question.getAnswer()
                );
            }

            System.out.println("Round Score: " + roundScore);
        }

        if (roundCompleted) {
            System.out.println("\nRound completed!");
        } else {
            System.out.println("\nRound stopped by player.");
        }

        System.out.println("Questions attempted: " + attempted);
        System.out.println("Round Score: " + roundScore);

        player.addScore(roundScore);

        System.out.println("Cumulative Score: " + player.getScore());

        if (roundScore > 0) {

            boolean saved = DatabaseManager.saveScore(
                    player.getUserId(),
                    roundScore,
                    currentDifficulty
            );

            if (saved) {
                System.out.println("Score saved successfully!");
            } else {
                System.out.println("Unable to save score.");
            }
        }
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
                        + min + " and " + max + "."
                );

            } catch (NumberFormatException e) {

                System.out.println("Please enter a valid number.");
            }
        }
    }

    private void displayScore() {

        System.out.println("\n========== YOUR SCORE ==========");
        System.out.println("Player: " + player.getName());
        System.out.println("Username: " + player.getUsername());
        System.out.println("Points earned this session: "
                + player.getSessionScore());
        System.out.println("Total Score: " + player.getScore());
        System.out.println("================================");
    }
}
