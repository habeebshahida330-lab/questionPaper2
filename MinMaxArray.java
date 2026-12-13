import java.util.Scanner;

public class MinMaxArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] values = new int[n];
        for (int i = 0; i < n; i++) values[i] = sc.nextInt();

        int smallest = values[0], greatest = values[0];
        for (int i = 1; i < n; i++) {
            if (values[i] < smallest) smallest = values[i];
            if (values[i] > greatest) greatest = values[i];
        }
        System.out.println("Smallest = " + smallest + ", Greatest = " + greatest);
    }
}
