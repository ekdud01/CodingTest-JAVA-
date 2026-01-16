import java.util.*;
// no.24696
public class D3_CuttingRectangular {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int T = sc.nextInt();

            for (int t = 1; t <= T; t++) {
                long A = sc.nextLong();
                long B = sc.nextLong();
                long C = sc.nextLong();

                if (A % 2 == 0 || B % 2 == 0 || C % 2 == 0) {
                    System.out.println(1);
                } else {
                    System.out.println(2);
                }
            }
        }
    }
}
