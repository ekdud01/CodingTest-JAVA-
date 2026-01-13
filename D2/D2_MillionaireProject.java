import java.util.*;
// no.1859
public class D2_MillionaireProject {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int T = sc. nextInt();

            for (int i = 1; i <= T; i++) {
                int N = sc.nextInt();
                int[] prices = new int[N];

                for (int j = 0; j < N; j++) {
                    prices[j] = sc.nextInt();
                }

                long maxProfit = 0;
                int maxPrice = 0;

                for (int k = N - 1; k >= 0; k--) {
                    if (prices[k] > maxPrice) {
                        maxPrice = prices[k];
                    } else {
                        maxProfit += (maxPrice - prices[k]);
                    }
                }
                System.out.println("#" + i + " " + maxProfit);
            }
        }
    }
}
