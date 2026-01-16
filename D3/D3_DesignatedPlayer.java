import java.util.*;
// no.23791
public class D3_DesignatedPlayer {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int T = sc.nextInt();

            for (int t = 1; t <= T; t++) {
                int N = sc.nextInt();

                int[] A = new int[N];
                for (int i = 0; i < N; i++) {
                    A[i] = sc.nextInt();
                }
                int[] B = new int[N];
                for (int i = 0; i < N; i++) {
                    B[i] = sc.nextInt();
                }

                boolean[] selected = new boolean[N + 1];

                char[] result = new char[N + 1];

                boolean isATurn = true;
                int totalSelected = 0;

                while (totalSelected < N) {
                    if (isATurn) {
                        for (int i = 0; i < N; i++) {
                            int player = A[i];
                            if (!selected[player]) {
                                selected[player] = true;
                                result[player] = 'A';
                                totalSelected++;
                                break;
                            }
                        }
                    } else {
                        for (int i = 0; i < N; i++) {
                            int player = B[i];
                            if (!selected[player]) {
                                selected[player] = true;
                                result[player] = 'B';
                                totalSelected++;
                                break;
                            }
                        }
                    }
                    isATurn = !isATurn;
                }
                StringBuilder sb = new StringBuilder();
                for (int i = 1; i <= N; i++) {
                    sb.append(result[i]);
                }
                System.out.println(sb.toString());
            }
        }
    }
}
