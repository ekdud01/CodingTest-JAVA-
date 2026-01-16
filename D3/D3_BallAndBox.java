import java.util.*;
// no.24369
public class D3_BallAndBox {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int T = sc.nextInt();
            
            for (int t = 1; t <= T; t++) {
                int B = sc.nextInt();
                int W = sc.nextInt();
                int X = sc.nextInt();
                int Y = sc.nextInt();
                int Z = sc.nextInt();

                int maxScore = Integer.MIN_VALUE;
                int start = Math.max(0, B-W);
                int end = B;

                for (int i = start; i <= end; i++) {
                    int blackInBlack = i;
                    int whiteInBlack = B - i;
                    int blackInWhite = B - i;
                    int whiteInWhite = W - (B - i);

                    if (whiteInBlack < 0 || whiteInBlack > W ||
                        whiteInWhite < 0 || whiteInWhite > W) {
                            continue;
                    }
                    
                    int score = blackInBlack * X + whiteInBlack * Z +
                                blackInWhite * Z + whiteInWhite * Y;
                    maxScore = Math.max(maxScore, score);
                }
                System.out.println(maxScore);
            }
        }
    }
}
