import java.util.*;
// no.2070
public class D1_BSS {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int T = sc.nextInt();

            for (int i = 1; i <= T; i++) {
                int a = sc.nextInt();
                int b = sc.nextInt();
                
                char result;
                if (a > b) {
                    result = '>';
                } else if (a < b) {
                    result = '<';
                } else {
                    result = '=';
                }
                System.out.println("#" + i + " " + result);
            }
        }
    }
}
