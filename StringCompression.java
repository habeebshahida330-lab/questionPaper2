import java.util.Scanner;

public class StringCompression {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String text = sc.next();

        if (text.isEmpty()) {
            System.out.println();
            return;
        }

        StringBuilder compressed = new StringBuilder();
        int count = 1;
        for (int i = 1; i < text.length(); i++) {
            if (text.charAt(i) == text.charAt(i - 1)) {
                count++;
            } else {
                compressed.append(text.charAt(i - 1)).append(count);
                count = 1;
            }
        }
        compressed.append(text.charAt(text.length() - 1)).append(count);
        System.out.println(compressed);
    }
}
