import java.util.*;
// no.1984
public class D2_MiddleAverageValue {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int T = sc.nextInt();

            for (int t = 1; t <= T; t++) {
                int[] numbers = new int[10];
                int sum = 0;

                for (int i = 0; i < 10; i++) {
                    numbers[i] = sc.nextInt();
                }

                Arrays.sort(numbers);

                for (int i = 1; i < 9; i++) {
                    sum += numbers[i];
                }

                long result = Math.round(sum / 8.0);

                System.out.println("#" + t + " " + result);
            }
        }
    }
}
