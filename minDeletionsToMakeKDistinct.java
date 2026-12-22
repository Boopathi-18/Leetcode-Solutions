import java.util.*;

public class minDeletionsToMakeKDistinct {

    public static void main(String[] args) {

        String s = "aabbcc";
        int k = 2;

        int[] freq = new int[26];

        for (char c : s.toCharArray()) {
            freq[c - 'a']++;
        }

        Arrays.sort(freq);

        int distinct = 0;

        for (int f : freq) {
            if (f > 0) {
                distinct++;
            }
        }

        int deletions = 0;

        for (int i = 0; i < 26 && distinct > k; i++) {

            if (freq[i] > 0) {
                deletions += freq[i];
                distinct--;
            }
        }

        System.out.println(deletions);
    }
}