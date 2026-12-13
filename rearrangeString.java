import java.util.*;

public class rearrangeString {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String s = sc.nextLine();

        StringBuilder result = new StringBuilder(s);

        for (int i = 1; i < s.length(); i += 2) {
            int digit = s.charAt(i) - '0';

            char ch = (char)(s.charAt(i - 1) + digit);

            result.setCharAt(i, ch);
        }

        System.out.println(result);
    }
}