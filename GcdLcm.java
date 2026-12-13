import java.util.Scanner;

public class GcdLcm {
    public static long gcd(long a, long b) {
        a = Math.abs(a);
        b = Math.abs(b);
        while (b != 0) {
            long remainder = a % b;
            a = b;
            b = remainder;
        }
        return a;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long a = sc.nextLong();
        long b = sc.nextLong();
        long gcdValue = gcd(a, b);
        long lcmValue = gcdValue == 0 ? 0 : Math.abs(a / gcdValue * b);

        System.out.println("GCD: " + gcdValue);
        System.out.println("LCM: " + lcmValue);
    }
}
