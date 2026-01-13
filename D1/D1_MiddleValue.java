import java.util.*;
// no.2063
public class D1_MiddleValue {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int N = sc.nextInt();

            int[] scores = new int[N];
            for (int i = 0; i < N; i++) {
                scores[i] = sc.nextInt();
            }
            Arrays.sort(scores);
            System.out.println(scores[N / 2]);
        }
    }    
}
