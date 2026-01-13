import java.util.*;
// no.2068
public class D1_MaxValue {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int T = sc.nextInt();

            for (int i = 1; i <= T; i++) {
                int max = Integer.MIN_VALUE;

                for (int j = 0; j < 10; j++) {
                    int num = sc.nextInt();
                    if (num > max) {
                        max = num;
                    }
                }
                System.out.println("#" + i + " " + max);
            }
        }
    }    
}
