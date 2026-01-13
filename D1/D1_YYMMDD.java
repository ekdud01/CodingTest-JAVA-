import java.util.*;
// no.2056
public class D1_YYMMDD {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int T = sc.nextInt();

            int[] daysInMonth = {0, 31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};
            for (int i = 1; i <= T; i++) {
                String dateStr = sc.next();

                int year = Integer.parseInt(dateStr.substring(0,4));
                int month = Integer.parseInt(dateStr.substring(4, 6));
                int day = Integer.parseInt(dateStr.substring(6, 8));

                boolean isValid = true;

                if (month < 1 || month > 12) {
                    isValid = false;
                }
                if (isValid) {
                    int maxDay = daysInMonth[month];
                    if (day < 1 || day > maxDay) {
                        isValid = false;
                    }
                }

                if (isValid) {
                    System.out.printf("#%d %04d/%02d/%02d%n", i, year, month, day);
                } else {
                    System.out.println("#" + i + " -1");
                }
            }
        }
    }    
}
