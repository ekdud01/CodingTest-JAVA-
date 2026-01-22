import java.util.*;
// no.24527
public class D4_AvoidingObstacles {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int T = sc.nextInt();

        for (int t = 1; t <= T; t++) {
            long x1 = sc.nextLong();
            long x2 = sc.nextLong();
            long y1 = sc.nextLong();
            long y2 = sc.nextLong();
            long k = sc.nextLong();

            long count = 0;

            // 맨해튼 거리 k 이내의 x 범위: -k ~ k
            long minX = -k;
            long maxX = k;

            for (long x = minX; x <= maxX; x++) {
                long maxReachY = k - Math.abs(x);
                
                // 1. y가 음수인 영역 (y < 0)
                // 하단 삼각형 영역의 개수: maxReachY (항상 0보다 큼)
                count += maxReachY;

                // 2. y가 0인 점 (x, 0)
                count += 1;

                // 3. y가 양수인 영역 (y > 0)
                if (maxReachY > 0) {
                    if (x < x1 || x > x2) {
                        // 장애물 좌우 영역: 장애물 방해 없이 maxReachY까지 도달 가능
                        count += maxReachY;
                    } else {
                        // 장애물과 겹치는 x 범위 (x1 <= x <= x2)
                        
                        // (1) 장애물 아래쪽 (0 < y < y1)
                        long below = Math.min(maxReachY, y1 - 1);
                        count += below;

                        // (2) 장애물 위쪽 (y > y2)
                        // 우회해서 도달 가능한 최대 y값 계산
                        long distViaLeft = Math.abs(x1 - 1) + Math.abs(x - (x1 - 1));
                        long distViaRight = Math.abs(x2 + 1) + Math.abs(x - (x2 + 1));
                        long actualMaxY = k - Math.min(distViaLeft, distViaRight);

                        if (actualMaxY > y2) {
                            count += (actualMaxY - y2);
                        }
                    }
                }
            }
            System.out.println("#" + t + " " + count);
        }
        sc.close();
    }
}