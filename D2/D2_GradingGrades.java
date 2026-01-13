import java.util.*;
// no.1983
public class D2_GradingGrades {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int T = sc.nextInt();

            String[] grades = {"A+", "A0", "A-", "B+", "B0", "B-", "C+", "C0", "C-", "D0"};

            for (int t = 1; t <= T; t++) {
                int N = sc.nextInt();
                int K = sc.nextInt();

                double[] totalScores = new double[N];
                double kScore = 0;

                for (int i = 0; i < N; i++) {
                    int mid = sc.nextInt();
                    int fin = sc.nextInt();
                    int ass = sc.nextInt();

                    double total = (mid * 0.35) + (fin * 0.45) + (ass * 0.20);
                    totalScores[i] = total;

                    if (i == K - 1) {
                        kScore = total;
                    }
                }
                Arrays.sort(totalScores);

                int rank = 0;
                for (int i = 0; i < N; i++) {
                    if (totalScores[i] == kScore) {
                        rank = N - 1 - i;
                        break;
                    }
                }
                String resultGrade = grades[rank / (N / 10)];
                System.out.println("#" + t + " " + resultGrade);
            }
        }
    }
}
