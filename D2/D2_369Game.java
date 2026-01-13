import java.util.*;
// no.1926
public class D2_369Game {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int N = sc.nextInt();

            for (int i = 1; i <= N; i++) {
                String numStr = String.valueOf(i);
                int clapCount = 0;

                for (int j = 0; j < numStr.length(); j++) {
                    char digit = numStr.charAt(j);
                    if (digit == '3' || digit == '6' || digit == '9') {
                        clapCount++;
                    }
                }

                if (clapCount > 0) {
                    for (int k = 0; k < clapCount; k++) {
                        System.out.print("-");
                    }
                } else {
                    System.out.print(i);
                }

                if (i < N) {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }
}
