import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class SortCharactersByFrequency {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String text = sc.next();
        Map<Character, Integer> frequency = new HashMap<>();

        for (char ch : text.toCharArray())
            frequency.put(ch, frequency.getOrDefault(ch, 0) + 1);

        List<Character> characters = new ArrayList<>(frequency.keySet());
        Collections.sort(characters, (a, b) -> {
            int comparison = Integer.compare(frequency.get(b), frequency.get(a));
            return comparison != 0 ? comparison : Character.compare(a, b);
        });

        StringBuilder result = new StringBuilder();
        for (char ch : characters)
            for (int i = 0; i < frequency.get(ch); i++) result.append(ch);
        System.out.println(result);
    }
}
