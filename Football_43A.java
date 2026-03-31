import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
public class Football_43A {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        HashMap<String, Integer> scores = new HashMap<>();
        for (int i = 0; i < n; i++) {
            String team = sc.next();
            scores.put(team, scores.getOrDefault(team, 0) + 1);
        }
        String winner = "";
        int maxGoals = -1;
        for (Map.Entry<String, Integer> entry : scores.entrySet()) {
            if (entry.getValue() > maxGoals) {
                maxGoals = entry.getValue();
                winner = entry.getKey();
            }
        }
        System.out.println(winner);
    }
}
