import java.util.Scanner;

public class StrongNumber {
    public static int factorial(int n) {
        int result = 1;
        for (int i = 2; i <= n; i++) result *= i;
        return result;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int number = sc.nextInt();
        int original = number, sum = 0;

        while (number > 0) {
            sum += factorial(number % 10);
            number /= 10;
        }
        System.out.println(sum == original ? "Strong Number" : "Not Strong Number");
    }
}
