import java.util.*;
// no.2007
public class D2_LengthOfPattern {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int T = sc.nextInt();

            for (int t = 1; t <= T; t++) {
                String str = sc.next();

                int period = 0;

                for (int len = 1; len <= 10; len++) {
                    String pattern = str.substring(0, len);
                    boolean isPeriod = true;

                    for (int i = len; i < str.length(); i += len) {
                        if (i + len > str.length()) {
                            isPeriod = false;
                            break;
                        }
                        String sub = str.substring(i, i + len);
                        if (!pattern.equals(sub)) {
                            isPeriod = false;
                            break;
                        }
                    }
                    if (isPeriod) {
                        period = len;
                        break;
                    }
                }
                System.out.println("#" + t + " " + period);
            }
        }
    }
}
