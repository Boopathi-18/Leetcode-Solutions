import java.util.*;

public class applydiscounts {

    public static void main(String[] args) {

        int n = 3;
        int discount = 50;

        int[] products = {1, 2, 3, 4, 5, 6, 7};
        int[] prices = {100, 200, 300, 400, 300, 200, 100};

        HashMap<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < products.length; i++) {
            map.put(products[i], prices[i]);
        }

        int count = 0;

        int[][] product = {
            {1, 2},
            {3, 7},
            {1, 2, 3},
            {4},
            {3, 4, 5, 6, 7}
        };

        int[][] amount = {
            {1, 2},
            {10, 10},
            {10, 10, 10},
            {1},
            {1, 1, 1, 1, 1}
        };

        for (int i = 0; i < product.length; i++) {

            count++;
            double total = 0;

            for (int j = 0; j < product[i].length; j++) {
                total += map.get(product[i][j]) * amount[i][j];
            }

            if (count % n == 0) {
                total = total * (100 - discount) / 100.0;
            }

            System.out.println(total);
        }
    }
}