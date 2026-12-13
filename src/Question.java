public class Question {
    private int id;
    private String difficulty;
    private String topic;
    private String code;
    private String answer;
    private int points;

    public Question(int id, String difficulty, String topic,
                    String code, String answer, int points) {
        this.id = id;
        this.difficulty = difficulty;
        this.topic = topic;
        this.code = code;
        this.answer = answer;
        this.points = points;
    }

    public int getId() {
        return id;
    }

    public String getDifficulty() {
        return difficulty;
    }

    public String getTopic() {
        return topic;
    }

    public String getCode() {
        return code;
    }

    public String getAnswer() {
        return answer;
    }

    public int getPoints() {
        return points;
    }
}