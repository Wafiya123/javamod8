import java.util.Arrays;

public static double findMedian(int[] arr) {
    Arrays.sort(arr);

    int n = arr.length;

    if (n % 2 == 1) {
        // Odd length
        return arr[n / 2];
    } else {
        // Even length
        return (arr[n / 2 - 1] + arr[n / 2]) / 2.0;
    }
}