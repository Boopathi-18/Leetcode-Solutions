import java.util.*;

public class uniqueBSTCount {

    public static int numTrees(int n) {

        int[] dp = new int[n + 1];

        dp[0] = 1;
        dp[1] = 1;

        for (int i = 2; i <= n; i++) {

            for (int j = 1; j <= i; j++) {

                dp[i] += dp[j - 1] * dp[i - j];

            }
        }

        return dp[n];
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter n: ");
        int n = sc.nextInt();

        System.out.println("Unique BST count: " + numTrees(n));

        sc.close();
    }
}