import java.util.*;
// no.25331
public class D4_MinimumCommonMultipleSet {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int T = sc.nextInt();

        for (int t = 1; t <= T; t++) {
            int nA = sc.nextInt();
            int nB = sc.nextInt();

            long[] A = new long[nA];
            for (int i = 0; i < nA; i++) {
                A[i] = sc.nextLong();
            }

            long[] B = new long[nB];
            for (int i = 0; i < nB; i++) {
                B[i] = sc.nextLong();
            }

            boolean aInB = check(A, B);
            boolean bInA = check(B, A);

            System.out.println("#" + t + " " + (aInB && bInA ? "=" : "!"));
        }
    }

    private static boolean check(long[] target, long[] base) {
        for (long x : target) {
            long currentLcm = 1;
            boolean first = true;

            for (long b : base) {
                if (x % b == 0) {
                    if (first) {
                        currentLcm = b;
                        first = false;
                    } else {
                        currentLcm = getLcm(currentLcm, b);
                    }
                }
            }
            if (first || currentLcm != x) {
                return false;
            }
        }
        return true;
    }

    private static long getGcd(long a, long b) {
        while (b > 0) {
            a %= b;
            long temp = a; 
            a = b;
            b = temp;
        }
        return a;
    }

    private static long getLcm(long a, long b) {
        if (a == 0 || b == 0) {
            return 0;
        }
        long gcd = getGcd(a, b);
        return (a / gcd) * b;
    }
}
