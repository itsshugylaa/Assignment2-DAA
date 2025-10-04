package cli;

import algorithms.Kadane;
import metrics.PerformanceTracker;

import java.util.Random;
import java.util.Scanner;

public class BenchmarkRunner {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int n;
        if (args.length > 0) {
            n = Integer.parseInt(args[0]);
        } else {
            System.out.print("Enter array size: ");
            n = scanner.nextInt();
        }

        int[] arr = generateRandomArray(n, -100, 100);
        System.out.println("Generated array: " + (n <= 20 ? java.util.Arrays.toString(arr) : "[Array too large to display]"));

        PerformanceTracker tracker = new PerformanceTracker();
        long startTime = System.nanoTime();
        Kadane.Result result = Kadane.findMaxSubarray(arr, tracker);
        long endTime = System.nanoTime();

        System.out.println("\n--- Kadane Algorithm Result ---");
        System.out.println("Max Subarray Sum: " + result.maxSum);
        System.out.println("Start Index: " + result.start);
        System.out.println("End Index: " + result.end);
        System.out.println("Comparisons: " + tracker.getComparisons());
        System.out.println("Array Accesses: " + tracker.getArrayAccesses());
        System.out.printf("Execution Time: %.3f ms\n", (endTime - startTime) / 1_000_000.0);
    }

    private static int[] generateRandomArray(int size, int min, int max) {
        Random rand = new Random();
        int[] arr = new int[size];
        for (int i = 0; i < size; i++) {
            arr[i] = rand.nextInt(max - min + 1) + min;
        }
        return arr;
    }
}