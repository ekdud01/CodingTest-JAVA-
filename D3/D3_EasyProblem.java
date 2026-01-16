import java.util.*;
// no.25655
public class D3_EasyProblem {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int T = sc.nextInt();

            for (int t = 1; t <= T; t++) {
                int X = sc.nextInt();
                StringBuilder sb = new StringBuilder();

                if (X == 1) {
                    System.out.println(0);
                    continue;
                }

                if (X % 2 != 0) {
                    sb.append('4');
                    X -= 1;
                }

                int countOfEight = X / 2;
                for (int i = 0; i < countOfEight; i++) {
                    sb.append('8');
                }
                System.out.println(sb.toString());
            }
        }
    }
}
