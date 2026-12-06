import java.util.Scanner;

public class arithmeticSlices {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] nums = new int[n];

        for (int i = 0; i < n; i++) {
            nums[i] = sc.nextInt();
        }

        int count = 0;
        int current = 0;

        for (int i = 2; i < n; i++) {

            if (nums[i] - nums[i - 1] ==
                nums[i - 1] - nums[i - 2]) {

                current++;
                count += current;

            } else {
                current = 0;
            }
        }

        System.out.println(count);

        sc.close();
    }
}