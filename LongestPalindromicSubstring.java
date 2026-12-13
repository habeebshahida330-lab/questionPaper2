import java.util.Scanner;

public class LongestPalindromicSubstring {
    public static String longestPalindrome(String text) {
        if (text == null || text.isEmpty()) return "";

        int start = 0;
        int end = 0;
        for (int center = 0; center < text.length(); center++) {
            int len1 = expand(text, center, center);
            int len2 = expand(text, center, center + 1);
            int length = Math.max(len1, len2);

            if (length > end - start) {
                start = center - (length - 1) / 2;
                end = center + length / 2;
            }
        }
        return text.substring(start, end + 1);
    }

    private static int expand(String text, int left, int right) {
        while (left >= 0 && right < text.length() && text.charAt(left) == text.charAt(right)) {
            left--;
            right++;
        }
        return right - left - 1;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String text = sc.nextLine().trim();
        System.out.println(longestPalindrome(text));
    }
}
