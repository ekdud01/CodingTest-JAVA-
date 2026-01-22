import java.math.*;
import java.util.*;
// no.25656
public class D4_CombinationOfEquatorialSeqences {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int T = sc.nextInt();

        for (int t = 1; t <= T; t++) {
            long ax = sc.nextLong();
            long rx = sc.nextLong();
            int nx = sc.nextInt();

            long ay = sc.nextLong();
            long ry = sc.nextLong();
            int ny = sc.nextInt();

            Set<BigInteger> set = new HashSet<>();

            addProgression(set, ax, rx, nx);
            addProgression(set, ay, ry, ny);

            System.out.println("#" + t + " " + set.size());
        }
    }

    private static void addProgression(Set<BigInteger> set, long a, long r, int n) {
        BigInteger firstTerm = BigInteger.valueOf(a);
        BigInteger commonRatio = BigInteger.valueOf(r);

        BigInteger current = firstTerm;

        for (int i = 0; i < n; i++) {
            if (i == 0) {
                set.add(firstTerm);
            } else {
                if (r == 0) {
                    set.add(BigInteger.ZERO);
                    break;
                } else if (r == 1) {
                    set.add(firstTerm);
                    break;
                } else if (a == 0) {
                    set.add(BigInteger.ZERO);
                    break;
                }

                current = current.multiply(commonRatio);
                set.add(current);
            }
        }
    }
}
