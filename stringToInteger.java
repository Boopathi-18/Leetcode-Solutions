import java.util.*;

public class stringToInteger {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String s = sc.nextLine();

        int i = 0;
        int n = s.length();

        // Remove spaces
        while (i < n && s.charAt(i) == ' ') {
            i++;
        }

        // Check sign
        int sign = 1;

        if (i < n && s.charAt(i) == '-') {
            sign = -1;
            i++;
        }
        else if (i < n && s.charAt(i) == '+') {
            i++;
        }

        long num = 0;

        while (i < n && Character.isDigit(s.charAt(i))) {

            int digit = s.charAt(i) - '0';

            num = num * 10 + digit;

            if (sign * num > Integer.MAX_VALUE) {
                num = Integer.MAX_VALUE;
                break;
            }

            if (sign * num < Integer.MIN_VALUE) {
                num = -(long)Integer.MIN_VALUE;
                break;
            }

            i++;
        }

        System.out.println((int)(sign * num));

        sc.close();
    }
}