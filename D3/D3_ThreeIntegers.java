import java.util.*;
// no.25695
public class D3_ThreeIntegers {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int T = sc.nextInt();

            for (int t = 1; t <= T; t++) {
                long x = sc.nextLong();
                long y = sc.nextLong();
                long z = sc.nextLong();

                long a = Math.min(x, z);
                long b = Math.min(x, y);
                long c = Math.min(y, z);


                if (Math.max(a, b) == x && Math.max(b, c) == y && Math.max(c, a) == z) {
                    System.out.println(a + " " + b + " " + c);
                } else {
                    System.out.println("-1 -1 -1");
                }
            }
        }
    }
}
