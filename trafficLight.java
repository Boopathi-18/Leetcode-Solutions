import java.util.*;
public class trafficLight {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int timer = sc.nextInt();

        if (timer == 0) {
            System.out.println("Green");
        }
        else if (timer == 30) {
            System.out.println("Orange");
        }
        else if (timer > 30 && timer <= 90) {
            System.out.println("Red");
        }
        else {
            System.out.println("Invalid");
        }
    }
}