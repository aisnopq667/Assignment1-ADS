package Task4;

import java.util.Scanner;

public class Main {
    static long calls = 0;

    public static long G(int n, long p, long q) {
        calls++;
        if (n == 0) return p;
        if (n == 1) return q;
        return G(n - 1, p, q) + G(n - 2, p, q);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextLong()) return;
        long p = sc.nextLong();
        long q = sc.nextLong();
        int n = sc.nextInt();

        if (n < 0) {
            System.out.println("Invalid input: n must be >= 0");
            return;
        }

        calls = 0;
        long res = G(n, p, q);
        System.out.println(res + " (calls: " + calls + ")");
    }
}