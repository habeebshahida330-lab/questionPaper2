import java.util.Scanner;

public class MajorityElement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] values = new int[n];
        for (int i = 0; i < n; i++) values[i] = sc.nextInt();

        int candidate = 0;
        int count = 0;
        for (int value : values) {
            if (count == 0) {
                candidate = value;
            }
            count += (value == candidate) ? 1 : -1;
        }

        count = 0;
        for (int value : values)
            if (value == candidate) count++;

        if (count > n / 2) System.out.println(candidate);
        else System.out.println("No Majority Element");
    }
}
