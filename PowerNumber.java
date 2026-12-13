import java.util.Scanner;

public class PowerNumber {
    public static long power(long x, int n) {
        if (n == 0) return 1;
        long half = power(x, n / 2);
        long result = half * half;
        return (n % 2 == 0) ? result : result * x;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long x = sc.nextLong();
        int n = sc.nextInt();
        System.out.println(power(x, n));
    }
}
