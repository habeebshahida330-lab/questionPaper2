import java.util.Scanner;
import java.util.Set;
import java.util.HashSet;
import java.util.PriorityQueue;

public class KthLargestDistinct {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        Set<Integer> distinct = new HashSet<>();
        for (int i = 0; i < n; i++) distinct.add(sc.nextInt());
        int k = sc.nextInt();

        PriorityQueue<Integer> maxHeap = new PriorityQueue<>((a, b) -> b - a);
        maxHeap.addAll(distinct);

        if (k < 1 || k > maxHeap.size()) {
            System.out.println("Invalid K");
            return;
        }
        for (int i = 1; i < k; i++) maxHeap.poll();
        System.out.println(maxHeap.peek());
    }
}
