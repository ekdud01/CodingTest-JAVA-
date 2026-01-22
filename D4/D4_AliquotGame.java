import java.util.*;
// no.25471
public class D4_AliquotGame {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int T = sc.nextInt();

        for (int t = 1; t <= T; t++) {
            long N = sc.nextLong();
            String winner = "";

            if (N % 2 != 0) {
                winner = "B";
            } else {
                if ((N & (N - 1)) == 0) {
                    int count = 0;
                    while (N > 1) {
                        N /= 2; 
                        count++;
                    }
                    if (count % 2 == 0) {
                        winner = "A";
                    } else {
                        winner = "B";
                    }
                } else {
                    winner = "A";
                }
            }
            System.out.println("#" + t + " " + winner);
        }
    }
}
