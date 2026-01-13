import java.util.*;
// no.2072
public class D1_OddValue {
    public static void main(String[] args) {
        try (Scanner scan = new Scanner(System.in)) {
            int T = scan.nextInt();

            for (int i = 1; i < T+1; i++) {
                int[] arr = new int[10];
                int odd = 0;

                for (int j = 0; j < arr.length; j++) {
                    arr[j] = scan.nextInt();
                }
                for (int a : arr) {
                    if (a % 2 == 1) {
                        odd += a;
                    }
                }
                System.out.println("#" + i + " " + odd);
            }
        }
    }
}