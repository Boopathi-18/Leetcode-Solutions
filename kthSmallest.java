import java.util.*;

public class kthSmallest {
    public static void main(String[] args) {
        int[][] matrix = {
            {1, 5, 9},
            {10, 11, 13},
            {12, 13, 15}
        };

        int k = 8;
        int n = matrix.length;

        int[] arr = new int[n * n];
        int index = 0;

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                arr[index++] = matrix[i][j];
            }
        }

        Arrays.sort(arr);

        System.out.println(arr[k - 1]);
    }
}