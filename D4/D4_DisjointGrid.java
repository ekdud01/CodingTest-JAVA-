import java.io.*;
import java.util.*;
// no.20731
public class D4_DisjointGrid {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int T_cases = Integer.parseInt(br.readLine().trim());

        for (int t = 1; t <= T_cases; t++) {
            int N = Integer.parseInt(br.readLine().trim());
            char[][] grid = new char[N + 1][N + 1];
            for (int i = 1; i <= N; i++) {
                String line = br.readLine();
                for (int j = 1; j <= N; j++) {
                    grid[i][j] = line.charAt(j - 1);
                }
            }

            if (solve(N, grid)) {
                System.out.println("#" + t + " YES");
            } else {
                System.out.println("#" + t + " NO");
            }
        }
    }

    private static boolean solve(int N, char[][] grid) {
        // '?' 칸들의 좌표를 리스트에 담음
        List<int[]> questions = new ArrayList<>();
        for (int i = 1; i <= N; i++) {
            for (int j = 1; j <= N; j++) {
                if (grid[i][j] == '?') {
                    // (i+K, j+K)의 공약수가 1보다 커야 함.
                    // 만약 i와 j의 차이가 1이라면 gcd(i+K, i+K+1)은 무조건 1이므로 불가능.
                    if (Math.abs(i - j) == 1) return false;
                    questions.add(new int[]{i, j});
                }
            }
        }

        // i == j 인 경우 gcd(i+K, i+K) = i+K 이므로 i+K > 1이면 항상 ?가 됨.
        // i != j 인 경우 gcd(i+K, j+K) = p (p > 1) 이라면 p는 |i-j|의 약수여야 함.
        
        // 각 '?' 칸을 해결할 수 있는 소수 p와 나머지 r의 쌍을 찾음
        // (i+K) % p == 0 이고 (j+K) % p == 0 이려면 i % p == j % p 여야 함.
        // 이때 K % p == (p - (i % p)) % p 가 됨.
        
        boolean[] solved = new boolean[questions.size()];
        int solvedCount = 0;

        // 2부터 N까지의 소수들에 대해 가능한 나머지 r을 체크
        for (int p = 2; p <= N; p++) {
            // 소수 판별
            boolean isPrime = true;
            for (int d = 2; d * d <= p; d++) {
                if (p % d == 0) { isPrime = false; break; }
            }
            if (!isPrime) continue;

            // p에 대해 가능한 나머지 r (0 ~ p-1)
            for (int r = 0; r < p; r++) {
                // K % p == r 이라고 가정할 때, '1'인 칸과 충돌하는지 확인
                boolean conflict = false;
                int targetRem = (p - r) % p; 
                // i % p == targetRem 이면 i + K 가 p의 배수가 됨.
                
                // 해당 r을 선택했을 때 '1'인 칸 중 gcd가 p의 배수가 되는 곳이 있는지 검사
                for (int i = 1; i <= N; i++) {
                    if (i % p == targetRem) {
                        for (int j = 1; j <= N; j++) {
                            if (j % p == targetRem && grid[i][j] == '1') {
                                conflict = true;
                                break;
                            }
                        }
                    }
                    if (conflict) break;
                }

                if (!conflict) {
                    // 이 r을 사용해서 해결할 수 있는 '?' 칸들을 체크
                    for (int k = 0; k < questions.size(); k++) {
                        if (solved[k]) continue;
                        int[] q = questions.get(k);
                        // i+K와 j+K가 모두 p의 배수여야 함
                        if (q[0] % p == targetRem && q[1] % p == targetRem) {
                            solved[k] = true;
                            solvedCount++;
                        }
                    }
                }
            }
        }

        // i == j 인 칸(주대각선)의 '?'는 K를 충분히 크게 잡으면 항상 해결 가능하므로 예외 처리
        for (int k = 0; k < questions.size(); k++) {
            if (!solved[k] && questions.get(k)[0] == questions.get(k)[1]) {
                solved[k] = true;
                solvedCount++;
            }
        }

        return solvedCount == questions.size();
    }
}