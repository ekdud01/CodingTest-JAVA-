import java.util.*;
// no.2050
public class D1_StringToNum {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            String str = sc.next();

            for (int i = 0; i < str.length(); i++) {
                char ch = str.charAt(i);
                int num = ch - 'A' + 1;

                if (i > 0) {
                    System.out.print(" ");
                }
                System.out.print(num);
            }
            System.out.println();
        }
    }
}
