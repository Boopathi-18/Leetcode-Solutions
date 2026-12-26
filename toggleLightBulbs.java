import java.util.*;

public class toggleLightBulbs {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] bulbs = new int[n];

        for (int i = 0; i < n; i++) {
            bulbs[i] = sc.nextInt();
        }

        TreeSet<Integer> set = new TreeSet<>();

        for (int bulb : bulbs) {
            if (set.contains(bulb)) {
                set.remove(bulb);
            } else {
                set.add(bulb);
            }
        }

        System.out.println(set);

        sc.close();
    }
}