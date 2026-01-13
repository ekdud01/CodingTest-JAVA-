import java.util.*;
// no.2005
public class D2_TriangleOfPascal {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int T = sc.nextInt();
            
            for (int t = 1; t <= T; t++) {
                int N = sc.nextInt();

                int[][] triangle = new int[N][N];

                for (int i = 0; i < N; i++) {
                    for (int j = 0; j <= i; j++) {
                        if (j == 0 || j == i) {
                            triangle[i][j] = 1;
                        } else {
                            triangle[i][j] = triangle [i - 1][j - 1] + triangle[i - 1][j];
                        }
                    }
                }
                System.out.println("#" + t);
                for (int i = 0; i < N; i++) {
                    for (int j = 0; j <= i; j++) {
                        System.out.print(triangle[i][j]);
                        if (j < i) {
                            System.out.print(" ");
                        }
                    }
                    System.out.println();
                }
            }
        }
    }
}
