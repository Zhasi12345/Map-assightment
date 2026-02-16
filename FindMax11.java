import java.util.HashMap;
import java.util.Map;

public class FindMax11 {
    public static void main(String[] args) {
        HashMap<String, Integer> scores = new HashMap<>();
        scores.put("Aida", 92);
        scores.put("Azat", 88);
        scores.put("Dana", 92);

        int maxScore = Integer.MIN_VALUE;

        for (int score : scores.values()) {
            if (score > maxScore) {
                maxScore = score;
            }
        }
        System.out.println("Max score: " + maxScore);
        System.out.println("Student(s) with max score:");

        for (Map.Entry<String, Integer> entry : scores.entrySet()) {
            if (entry.getValue() == maxScore) {
                System.out.println(entry.getKey());
            }
        }
    }
}