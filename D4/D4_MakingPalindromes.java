import java.util.*;
// no.23005
public class D4_MakingPalindromes {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();

        for (int t = 1; t <= T; t++) {
            String s = sc.next();
            System.out.println(solve(s));
        }
    }

    private static int solve(String s) {
        int left = 0;
        int right = s.length() - 1;
        int count = 0;

        while (left < right) {
            char lChar = s.charAt(left);
            char rChar = s.charAt(right);

            if (lChar == rChar) {
                left++;
                right--;
            } else {
                if (lChar == 'x') {
                    left++;
                    count++;
                } else if (rChar == 'x') {
                    right--;
                    count++;
                } else {
                    return -1;
                }
            }
        }
        return count;
    }
}
