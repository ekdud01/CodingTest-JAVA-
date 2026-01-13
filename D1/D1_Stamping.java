import java.util.*;
// no.2046
public class D1_Stamping {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int N = sc.nextInt();

            for (int i = 0; i < N; i++) {
                System.out.print("#");
            }
            System.out.println();
        }
    }
}
