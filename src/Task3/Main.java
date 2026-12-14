package Task3;

import java.util.Scanner;

public class Main {
    static long linearCalls = 0;
    static long fastCalls = 0;

    public static long powerLinear(long a, long n, long m) {
        linearCalls++;
        if (m == 1) return 0;
        if (n == 0) return 1 % m;
        return ((a % m) * powerLinear(a, n - 1, m)) % m;
    }

    public static long powerFast(long a, long n, long m) {
        fastCalls++;
        if (m == 1) return 0;
        if (n == 0) return 1 % m;
        long half = powerFast(a, n / 2, m);
        long halfSq = (half * half) % m;
        if (n % 2 == 0) {
            return halfSq;
        } else {
            return ((a % m) * halfSq) % m;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextLong()) return;
        long a = sc.nextLong();
        long n = sc.nextLong();
        long m = sc.nextLong();

        if (n < 0 || m <= 0) {
            System.out.println("Invalid input: n must be >= 0 and m > 0");
            return;
        }

        linearCalls = 0;
        long res1 = powerLinear(a, n, m);
        fastCalls = 0;
        long res2 = powerFast(a, n, m);

        System.out.println("Linear: " + res1 + " (calls: " + linearCalls + ")");
        System.out.println("Fast:   " + res2 + " (calls: " + fastCalls + ")");
    }
}