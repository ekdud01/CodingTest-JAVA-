import java.util.*;
// no.24524
public class D3_LevelUp {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int T = sc.nextInt();

            for (int t = 1; t <= T; t++) {
                int N = sc.nextInt();
                int[] X = new int[N];

                for (int i = 0; i < N; i++) {
                    X[i] = sc.nextInt();
                }

                int totalDistance = 0;
                for (int i = 0; i < N - 1; i++) {
                    totalDistance += Math.abs(X[i + 1] - X[i]);
                }

                int maxBenefit = 0;
                for (int i = 1; i < N - 1; i++) {
                    int original = Math.abs(X[i] - X[i - 1]) + Math.abs(X[i + 1] - X[i]);
                    int skip = Math.abs(X[i + 1] - X[i - 1]);
                    
                    int benefit = original - skip;
                    if (benefit > maxBenefit) {
                        maxBenefit = benefit;
                    }
                }
                System.out.println(totalDistance - maxBenefit);
            }
        }
    }
}
