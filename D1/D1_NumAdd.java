import java.util.*;
// no.2058
public class D1_NumAdd {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int N = sc.nextInt();
            int sum = 0;

            while (N > 0) {
                sum += N % 10;
                N /= 10;
            }
            System.out.println(sum);
        }
    }
}
