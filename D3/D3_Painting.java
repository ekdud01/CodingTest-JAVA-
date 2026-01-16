import java.util.*;
// no.25469
public class D3_Painting {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int T = sc.nextInt();

            for (int t = 1; t <= T; t++) {
                int H = sc.nextInt();
                int W = sc.nextInt();
                char[][] grid = new char[H][W];

                boolean allWhite = true;
                for (int i = 0; i < H; i++) {
                    String line = sc.next();
                    for (int j = 0; j < W; j++) {
                        grid[i][j] = line.charAt(j);
                        if (grid[i][j] == '#') {
                            allWhite = false;
                        }
                    }
                }
                
                if (allWhite) {
                    System.out.println(0);
                    continue;
                }

                int fullRows = 0;
                for (int i = 0; i < H; i++) {
                    boolean isFull = true;
                    for (int j = 0; j < W; j++) {
                        if (grid[i][j] == '.') {
                            isFull = false;
                            break;
                        }
                    }
                    if (isFull) {
                        fullRows++;
                    }
                }

                int fullCols = 0;
                for (int j = 0; j < W; j++) {
                    boolean isFull = true;
                    for (int i = 0; i < H; i++) {
                        if (grid[i][j] == '.') {
                            isFull = false;
                            break;
                        }
                    }
                    if (isFull) {
                        fullCols++;
                    }
                }

                if (fullRows == H && fullCols == W) {
                    System.out.println(Math.min(H, W));
                } else {
                    System.out.println(fullRows + fullCols);
                }
            }
        }
    }
}
