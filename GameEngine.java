import java.io.File;
import java.util.Scanner;

public class GameEngine {

    private Scanner scanner;
    private Judge judge;
    private Case[] cases;

    public GameEngine() {
        scanner = new Scanner(System.in);
        cases = new Case[] {
            new Case("cases/case1.txt", 1, new int[]{2, 2, 2}),
            new Case("cases/case2.txt", 2, new int[]{2, 2, 2}),
            new Case("cases/case3.txt", 1, new int[]{2, 2, 2})
        };
    }

    public void start() {
        printLine();
        System.out.println("       COURT IS IN SESSION");
        System.out.println("    A Legal Education Text Game");
        printLine();
        System.out.print("Enter your name, Judge: ");
        String name = scanner.nextLine().trim();
        judge = new Judge(name.isEmpty() ? "Unknown" : name);

        System.out.println("\nWelcome, Judge " + judge.getName() + ". You will hear 3 cases.");
        System.out.println("Study the facts. Pick your verdict. Learn what history decided.");
        pause();

        for (int i = 0; i < cases.length; i++) {
            playCase(cases[i], i + 1);
        }

        printLegacy();
        scanner.close();
    }

    private void playCase(Case c, int num) {
        printLine();
        printSection(c.getFilename(), "HEADER");
        printLine();

        printSection(c.getFilename(), "LESSON");   pause();
        printSection(c.getFilename(), "SITUATION"); pause();
        printSection(c.getFilename(), "PROSECUTION");
        printSection(c.getFilename(), "DEFENSE");   pause();
        printSection(c.getFilename(), "EVIDENCE");
        printSection(c.getFilename(), "BAILIFF");   pause();
        printSection(c.getFilename(), "VERDICTS");

        int verdict = getInput(1, 3);
        printLine();

        boolean right = (verdict == c.getCorrectVerdict());
        if (right) {
            System.out.println("CORRECT! Your ruling matches history. Well done, Judge " + judge.getName() + ".");
            judge.addScore(30);
        } else {
            System.out.println("History ruled differently. See below.");
            judge.addScore(10);
        }
        judge.recordVerdict(right);

        System.out.println();
        printSection(c.getFilename(), "OUTCOME");
        printSection(c.getFilename(), "QUOTE");
        pause();

        runQuiz(c);
    }

    private void runQuiz(Case c) {
        printLine();
        System.out.println("QUICK QUIZ:");
        System.out.println();

        String[] questions = readList(c.getFilename(), "QUESTIONS");
        String[] feedback  = readList(c.getFilename(), "FEEDBACK");
        int[] answers      = c.getQuizAnswers();

        for (int i = 0; i < questions.length; i++) {
            System.out.println("Q" + (i + 1) + ". " + questions[i]);
            printSection(c.getFilename(), "CHOICES" + (i + 1));
            int ans = getInput(1, 2);
            if (ans == answers[i]) {
                System.out.println("Correct!\n");
                judge.addScore(10);
            } else {
                System.out.println(feedback[i] + "\n");
            }
        }
        pause();
    }

    private void printLegacy() {
        printLine();
        System.out.println("        YOUR JUDICIAL LEGACY");
        printLine();
        System.out.println("Judge         : " + judge.getName());
        System.out.println("Cases matched : " + judge.getCorrect() + " / " + judge.getTotal());
        System.out.println("Final score   : " + judge.getScore());
        System.out.println();

        int s = judge.getScore();
        if      (s >= 110) System.out.println("Rating: CHIEF JUSTICE - You think like a real judge.");
        else if (s >= 80)  System.out.println("Rating: SENIOR JUDGE  - Solid reasoning.");
        else if (s >= 50)  System.out.println("Rating: ASSOCIATE     - Good effort. Review the cases.");
        else               System.out.println("Rating: LAW STUDENT   - Keep studying!");

        System.out.println();
        System.out.println("THREE LESSONS FROM TODAY:");
        System.out.println("  Donoghue  ->  Duty of care EXISTS");
        System.out.println("  Palsgraf  ->  Only for FORESEEABLE harm");
        System.out.println("  Katko     ->  Force must be PROPORTIONATE");
        printLine();
        System.out.println("Court is adjourned. Thanks, Judge " + judge.getName() + ".");
        printLine();
    }

    // reads and prints all lines between [TAG] and the next [TAG]
    private void printSection(String filename, String tag) {
        try {
            Scanner fs = new Scanner(new File(filename));
            boolean printing = false;
            while (fs.hasNextLine()) {
                String line = fs.nextLine();
                if (line.equals("[" + tag + "]")) {
                    printing = true;
                } else if (line.startsWith("[") && printing) {
                    break;
                } else if (printing) {
                    System.out.println(line);
                }
            }
            fs.close();
        } catch (Exception e) {
            System.out.println("Error loading: " + filename);
        }
    }

    // reads a tagged section and returns each non-empty line as a String array
    private String[] readList(String filename, String tag) {
        String[] result = new String[10];
        int count = 0;
        try {
            Scanner fs = new Scanner(new File(filename));
            boolean reading = false;
            while (fs.hasNextLine()) {
                String line = fs.nextLine();
                if (line.equals("[" + tag + "]")) {
                    reading = true;
                } else if (line.startsWith("[") && reading) {
                    break;
                } else if (reading && !line.trim().isEmpty()) {
                    result[count++] = line;
                }
            }
            fs.close();
        } catch (Exception e) {
            System.out.println("Error loading: " + filename);
        }
        String[] trimmed = new String[count];
        for (int i = 0; i < count; i++) trimmed[i] = result[i];
        return trimmed;
    }

    private void printLine() {
        System.out.println("---------------------------------------------");
    }

    private void pause() {
        System.out.println();
        System.out.print("[Press Enter to continue...]");
        scanner.nextLine();
        System.out.println();
    }

    private int getInput(int min, int max) {
        int choice = -1;
        while (choice < min || choice > max) {
            System.out.print("Enter choice (" + min + "-" + max + "): ");
            try {
                choice = Integer.parseInt(scanner.nextLine().trim());
                if (choice < min || choice > max)
                    System.out.println("Please enter a number between " + min + " and " + max + ".");
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Enter a number.");
            }
        }
        return choice;
    }
}
