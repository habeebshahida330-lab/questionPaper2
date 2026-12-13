import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class WordBreak {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String text = sc.next();
        int dictionarySize = sc.nextInt();
        Set<String> dictionary = new HashSet<>();
        for (int i = 0; i < dictionarySize; i++) dictionary.add(sc.next());

        boolean[] dp = new boolean[text.length() + 1];
        dp[0] = true;
        for (int i = 1; i <= text.length(); i++) {
            for (int j = 0; j < i; j++) {
                if (dp[j] && dictionary.contains(text.substring(j, i))) {
                    dp[i] = true;
                    break;
                }
            }
        }
        System.out.println(dp[text.length()]);
    }
}
