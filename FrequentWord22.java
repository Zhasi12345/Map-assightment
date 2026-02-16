import java.util.HashMap;
import java.util.Map;

public class FrequentWord22 {
    public static void main(String[] args) {
        String text = "java is fun and java is powerful and fun";
        String[] words = text.split(" ");

        HashMap<String, Integer> freq = new HashMap<>();
        for (String w : words) {
            freq.put(w, freq.getOrDefault(w, 0) + 1);
        }

        String first = null, second = null;
        int max1 = 0, max2 = 0;

        for (Map.Entry<String, Integer> e : freq.entrySet()) {
            int v = e.getValue();
            if (v > max1) {
                max2 = max1;
                second = first;
                max1 = v;
                first = e.getKey();
            } else if (v > max2) {
                max2 = v;
                second = e.getKey();
            }
        }

        System.out.println("Top 1: " + first);
        System.out.println("Top 2: " + second);
    }
}