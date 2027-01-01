import java.util.Scanner;

public class firstBadVersion {

    public static int firstBadVersion(int n, int bad) {
        int left = 1;
        int right = n;

        while (left < right) {
            int mid = left + (right - left) / 2;

            if (mid >= bad) {
                right = mid;
            } else {
                left = mid + 1;
            }
        }

        return left;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int bad = sc.nextInt();

        System.out.println(firstBadVersion(n, bad));

        sc.close();
    }
}