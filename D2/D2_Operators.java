import java.util.*;
// no.21425
// Grid
public class D2_Operators {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int T = sc.nextInt();

            for (int i = 0; i < T; i++) {
                long A = sc.nextLong();
                long B = sc.nextLong();
                long N = sc.nextLong();

                if (A > N || B > N) {
                    System.out.println(0);
                    continue;
                }

                long x = A;
                long y = B;
                int count = 0;

                while (x <= N && y <= N) {
                    if (x < y) {
                        x += y;
                    } else {
                        y += x;
                    }
                    count++;
                }
                System.out.println(count);
            }
        }
    }
}
