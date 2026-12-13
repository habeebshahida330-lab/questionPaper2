import java.util.Scanner;

public class CountInversions {
    public static long mergeSort(int[] arr, int[] temp, int left, int right) {
        long inversions = 0;
        if (left < right) {
            int middle = left + (right - left) / 2;
            inversions += mergeSort(arr, temp, left, middle);
            inversions += mergeSort(arr, temp, middle + 1, right);
            inversions += merge(arr, temp, left, middle, right);
        }
        return inversions;
    }

    public static long merge(int[] arr, int[] temp, int left, int middle, int right) {
        for (int i = left; i <= right; i++) temp[i] = arr[i];

        long inversions = 0;
        int i = left, j = middle + 1, k = left;
        while (i <= middle && j <= right) {
            if (temp[i] <= temp[j]) arr[k++] = temp[i++];
            else {
                arr[k++] = temp[j++];
                inversions += middle - i + 1;
            }
        }
        while (i <= middle) arr[k++] = temp[i++];
        while (j <= right) arr[k++] = temp[j++];
        return inversions;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) arr[i] = sc.nextInt();
        System.out.println(mergeSort(arr, new int[n], 0, n - 1));
    }
}
