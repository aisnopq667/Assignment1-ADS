package Task6;

import java.util.Scanner;

public class Main {
    static long calls = 0;
    static long moves = 0;

    public static void hanoi(int n, char from, char to, char aux) {
        calls++;
        if (n == 0) return;
        hanoi(n - 1, from, aux, to);
        moves++;
        System.out.println("disk " + n + ": " + from + "->" + to);
        hanoi(n - 1, aux, to, from);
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
        moves = 0;
        hanoi(n, 'A', 'C', 'B');
        System.out.println(moves + " (calls: " + calls + ")");
    }
}