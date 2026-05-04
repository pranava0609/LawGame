public class Case {
    private String filename;
    private int correctVerdict;
    private int[] quizAnswers;

    public Case(String filename, int correctVerdict, int[] quizAnswers) {
        this.filename      = filename;
        this.correctVerdict = correctVerdict;
        this.quizAnswers   = quizAnswers;
    }

    public String getFilename()       { return filename; }
    public int getCorrectVerdict()    { return correctVerdict; }
    public int[] getQuizAnswers()     { return quizAnswers; }
}
