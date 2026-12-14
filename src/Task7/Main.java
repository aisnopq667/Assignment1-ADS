package Task7;

import java.util.Scanner;

public class Main {
    static long calls = 0;

    public static void generateBrackets(int n, int open, int close, String current) {
        calls++;
        if (current.length() == 2 * n) {
            System.out.print(current + " ");
            return;
        }
        if (open < n) {
            generateBrackets(n, open + 1, close, current + "(");
        }
        if (close < open) {
            generateBrackets(n, open, close + 1, current + ")");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextInt()) return;
        int n = sc.nextInt();

        if (n < 0) {
            System.out.println("Invalid input: n must be >= 0");
            return;
        }

        calls = 0;
        generateBrackets(n, 0, 0, "");
        System.out.println("\n(calls: " + calls + ")");
    }
}