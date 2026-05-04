public class Judge {
    private String name;
    private int score;
    private int correct;
    private int total;

    public Judge(String name) {
        this.name = name;
        this.score = 0;
        this.correct = 0;
        this.total = 0;
    }

    public void addScore(int points)          { score += points; }
    public void recordVerdict(boolean right)  { total++; if (right) correct++; }

    public String getName()   { return name; }
    public int getScore()     { return score; }
    public int getCorrect()   { return correct; }
    public int getTotal()     { return total; }
}

