import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Scanner;
import java.util.Set;

public class ArrayIntersection {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n1 = sc.nextInt();
        Set<Integer> set1 = new LinkedHashSet<>();
        for (int i = 0; i < n1; i++) set1.add(sc.nextInt());

        int n2 = sc.nextInt();
        Set<Integer> set2 = new HashSet<>();
        for (int i = 0; i < n2; i++) set2.add(sc.nextInt());

        System.out.print("[");
        boolean first = true;
        for (int value : set1) {
            if (set2.contains(value)) {
                if (!first) System.out.print(", ");
                System.out.print(value);
                first = false;
            }
        }
        System.out.println("]");
    }
}
