import java.util.*;

public class customerOrder {
    public static void main(String[] args) {

        String[] customers = {"Joe", "Henry", "Sam", "Max"};
        int[] customerIds = {1, 2, 3, 4};

        int[] orderCustomerIds = {3, 1};

        for (int i = 0; i < customers.length; i++) {
            boolean found = false;

            for (int id : orderCustomerIds) {
                if (customerIds[i] == id) {
                    found = true;
                    break;
                }
            }

            if (!found) {
                System.out.println(customers[i]);
            }
        }
    }
}