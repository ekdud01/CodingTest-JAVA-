import java.util.*;
// no.2071
public class D1_AverageValue {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int T = sc.nextInt();

            for (int i = 1; i <= T; i++) {
                int sum = 0;

                for (int j = 0; j < 10; j++) {
                    int num = sc.nextInt();
                    sum += num;
                }

                double average = sum / 10.0;
                int rounded = (int) Math.round(average);

                System.out.println("#" + i + " " + rounded);
            }
        }
    }
}
