import java.util.*;

public class checkstringprefix {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String s = sc.nextLine();

        int n = sc.nextInt();

        String[] words = new String[n];

        for (int i = 0; i < n; i++) {
            words[i] = sc.next();
        }

        String str = "";

        for (int i = 0; i < n; i++) {

            str = str + words[i];

            if (str.equals(s)) {
                System.out.println(true);
                return;
            }

            if (str.length() > s.length()) {
                System.out.println(false);
                return;
            }
        }

        System.out.println(false);
    }
}