package Task2;

import java.util.Scanner;

public class Main {
    static long calls = 0;

    public static int findMax(int[] arr, int index) {
        calls++;
        if (index == arr.length - 1) {
            return arr[index];
        }
        int maxRest = findMax(arr, index + 1);
        return Math.max(arr[index], maxRest);
    }

    public static int[] readArray(Scanner sc, int[] arr, int idx) {
        if (idx == arr.length) return arr;
        arr[idx] = sc.nextInt();
        return readArray(sc, arr, idx + 1);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextInt()) return;
        int n = sc.nextInt();

        if (n <= 0) {
            System.out.println("Invalid input: array size must be > 0");
            return;
        }

        int[] arr = readArray(sc, new int[n], 0);
        calls = 0;
        int maxVal = findMax(arr, 0);
        System.out.println(maxVal + " (calls: " + calls + ")");
    }
}