import java.util.*;
// no.2001
public class D2_TheEradicationOfFlies {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int T = sc.nextInt();

            for (int t = 1; t <= T; t++) {
                int N = sc.nextInt();
                int M = sc.nextInt();

                int[][] flies = new int[N][N];
                for (int i = 0; i < N; i++) {
                    for (int j = 0; j < N; j++) {
                        flies[i][j] = sc.nextInt();
                    }
                }

                int maxSum = 0;

                for (int i = 0; i <= N - M; i++) {
                    for (int j = 0; j <= N - M; j++) {
                        int sum = 0;
                        for (int x = i; x < i + M; x++) {
                            for (int y = j; y < j + M; y++) {
                                sum += flies[x][y];
                            }
                        }

                        if (sum > maxSum) {
                            maxSum = sum;
                        }
                    }
                }
                System.out.println("#" + t + " " + maxSum);
            }
        }
    }
}
