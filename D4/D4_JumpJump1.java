import java.util.*;
// no.25697
public class D4_JumpJump1 {
    static int N;
    static long X;
    static int[] d;
    static long cycleSum;
    static long cycleMax;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextInt()) return;
        int T = sc.nextInt();

        for (int t = 1; t <= T; t++) {
            N = sc.nextInt();
            X = Math.abs(sc.nextLong());
            d = new int[N];
            cycleSum = 0;
            cycleMax = 0;

            for (int i = 0; i < N; i++) {
                d[i] = sc.nextInt();
                cycleSum += d[i];
                cycleMax = Math.max(cycleMax, d[i]);
            }

            if (X == 0) {
                System.out.println("#" + t + " 0");
                continue;
            }

            // 이진 탐색 범위 설정
            long low = 1, high = 4000000000L; 
            long ans = -1;

            while (low <= high) {
                long mid = (low + high) / 2;
                if (canReach(mid)) {
                    ans = mid;
                    high = mid - 1;
                } else {
                    low = mid + 1;
                }
            }

            System.out.println("#" + t + " " + ans);
        }
        sc.close();
    }

    static boolean canReach(long k) {
        if (k <= 0) return false;

        long currentSum = 0;
        long currentMax = 0;

        long fullCycles = k / N;
        int remains = (int) (k % N);

        // 1. 점프 거리의 총합(currentSum) 계산
        currentSum = fullCycles * cycleSum;
        for (int i = 0; i < remains; i++) {
            currentSum += d[i];
        }

        // 2. 최대 점프 거리(currentMax) 계산
        if (fullCycles > 0) {
            currentMax = cycleMax;
        } else {
            for (int i = 0; i < remains; i++) {
                currentMax = Math.max(currentMax, d[i]);
            }
        }

        // [핵심 조건]
        // 점프가 1번일 때는 반드시 거리가 X와 정확히 일치해야 함
        if (k == 1) {
            return d[0] == X;
        }

        // 점프가 2번 이상일 때: 삼각형 부등식의 확장 (다각형 폐곡선 조건)
        // 가장 긴 변(Max(currentMax, X))이 나머지 모든 변의 합보다 작거나 같아야 함
        long totalMax = Math.max(currentMax, X);
        return (currentSum >= X) && (totalMax * 2 <= currentSum + X);
    }
}