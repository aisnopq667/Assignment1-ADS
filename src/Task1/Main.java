package Task1;

import java.util.Scanner;

public class Main {
    static long calls = 0;

    public static int sumDigits(int n, int b) {
        calls++;
        if (n < b) {
            return n;
        }
        return (n % b) + sumDigits(n / b, b);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextInt()) return;
        int n = sc.nextInt();
        int b = sc.nextInt();

        if (n < 0 || b < 2) {
            System.out.println("Invalid input: n must be >= 0 and b >= 2");
            return;
        }

        calls = 0;
        int res = sumDigits(n, b);
        System.out.println(res + " (calls: " + calls + ")");
    }
}
