import java.util.Scanner;

public class CountEvenOddDigits {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int number = sc.nextInt();
        int even = 0, odd = 0;

        if (number == 0) even = 1;
        while (number != 0) {
            int digit = number % 10;
            if (digit % 2 == 0) even++;
            else odd++;
            number /= 10;
        }
        System.out.println("Even Digits = " + even + ", Odd Digits = " + odd);
    }
}
