import java.util.*;
// no.25330
public class D3_DistanceString {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int T = sc.nextInt();

            for (int t = 1; t <= T; t++) {
                String str = sc.next();

                if (isValidLangford(str)) {
                    System.out.println("yes");
                } else {
                    System.out.println("no");
                }
            }
        }
    }

    private static boolean isValidLangford(String s) {
        List<Integer>[] positions = new ArrayList[10];
        for (int i = 0; i < 10; i++) {
            positions[i] = new ArrayList<>();
        }

        for (int i = 0; i < s.length(); i++) {
            int digit = s.charAt(i) - '0';
            positions[digit].add(i);
        }

        for (int d = 0; d < 10; d++) {
            int count = positions[d].size();

            if (count == 0) {
                continue;
            }
            if (count != 2) {
                return false;
            }

            int firstIdx = positions[d].get(0);
            int secondIdx = positions[d].get(1);
            if (Math.abs(secondIdx - firstIdx) - 1 != d) {
                return false;
            }
        }
        return true;
    }
}
