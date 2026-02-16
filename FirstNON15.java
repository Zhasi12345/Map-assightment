import java.util.HashMap;

public class FirstNON15 {
    public static void main(String[] args) {
        String s = "swiss";
        HashMap<Character, Integer> map = new HashMap<>();

        for (char c : s.toCharArray()) {
            map.put(c, map.getOrDefault(c, 0) + 1);
        }
        boolean found = false;
        for (char c : s.toCharArray()) {
            if (map.get(c) == 1) {
                System.out.println(c);
                found = true;
                break;
            }
        }
        if (!found) {
            System.out.println("None");
        }
    }
}