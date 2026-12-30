import java.util.*;

public class kthDistinctElement {
    public static void main(String[] args) {

        String[] arr = {"d", "b", "c", "b", "c", "a"};
        int k = 2;

        String result = kthDistinct(arr, k);

        System.out.println(result);
    }

    public static String kthDistinct(String[] arr, int k) {

        for (int i = 0; i < arr.length; i++) {
            int count = 0;

            for (int j = 0; j < arr.length; j++) {
                if (arr[i].equals(arr[j])) {
                    count++;
                }
            }

            if (count == 1) {
                k--;

                if (k == 0) {
                    return arr[i];
                }
            }
        }

        return "";
    }
}