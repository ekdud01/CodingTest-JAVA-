import java.util.*;
// no.1986
public class D2_ZigzagNumber {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int T = sc.nextInt();

            for (int t = 1; t <= T; t++) {
                int N = sc.nextInt();
                int sum = 0;

                for (int i = 1; i <= N; i++) {
                    if (i % 2 == 1) {
                        sum += i;
                    } else {
                        sum -= i;
                    }
                }
                System.out.println("#" + t + " " + sum);
            }
        }
    }
}
