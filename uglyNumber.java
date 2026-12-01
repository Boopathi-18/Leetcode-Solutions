import java.util.*;

public class uglyNumber {

    static long gcd(long a, long b) {
        while (b != 0) {
            long temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }

    static long lcm(long a, long b) {
        return (a / gcd(a, b)) * b;
    }

    static int nthUglyNumber(int n, int a, int b, int c) {

        long ab = lcm(a, b);
        long bc = lcm(b, c);
        long ac = lcm(a, c);
        long abc = lcm(ab, c);

        long left = 1;
        long right = (long) n * Math.min(a, Math.min(b, c));

        while (left < right) {

            long mid = left + (right - left) / 2;

            long count = mid / a + mid / b + mid / c
                    - mid / ab - mid / bc - mid / ac
                    + mid / abc;

            if (count >= n) {
                right = mid;
            } else {
                left = mid + 1;
            }
        }

        return (int) left;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();

        System.out.println(nthUglyNumber(n, a, b, c));

        sc.close();
    }
}