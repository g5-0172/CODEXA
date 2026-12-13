
public class Player {

    private int userId;
    private String name;
    private String username;
    private int score;
    private int sessionScore;

    public Player(int userId, String name, String username,
                  int previousScore) {

        this.userId = userId;
        this.name = name;
        this.username = username;
        this.score = previousScore;
        this.sessionScore = 0;
    }

    public int getUserId() {
        return userId;
    }

    public String getName() {
        return name;
    }

    public String getUsername() {
        return username;
    }

    public int getScore() {
        return score;
    }

    public int getSessionScore() {
        return sessionScore;
    }

    public void addScore(int points) {
        score += points;
        sessionScore += points;
    }
}
