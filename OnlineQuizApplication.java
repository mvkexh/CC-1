
import java.util.*;

public class OnlineQuizApplication {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String[] questions = {
                "Capital of India?",
                "2 + 2 = ?",
                "Java is ?"
        };

        String[][] options = {
                {"1.Delhi", "2.Mumbai", "3.Chennai", "4.Kolkata"},
                {"1.3", "2.4", "3.5", "4.6"},
                {"1.OS", "2.Language", "3.Browser", "4.Hardware"}
        };

        int[] answers = {1, 2, 2};
        int score = 0;

        for (int i = 0; i < questions.length; i++) {
            System.out.println("\n" + questions[i]);
            for (String opt : options[i])
                System.out.println(opt);

            int user = sc.nextInt();
            if (user == answers[i])
                score++;
        }

        System.out.println("\nScore = " + score + "/" + questions.length);
    }
}