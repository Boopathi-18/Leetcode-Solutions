import java.util.*;

public class firstPalindrome {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String s = sc.next();

        int n = s.length();
        int ans = -1;

        for (int i = 0; i < n; i++) {
            if (s.charAt(i) == s.charAt(n - i - 1)) {
                ans = i;
                break;
            }
        }

        System.out.println(ans);

        sc.close();
    }
}