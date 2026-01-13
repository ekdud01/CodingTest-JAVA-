import java.util.*;
// no.1989
public class D2_PalindromeTest {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int T = sc.nextInt();

            for (int t = 1; t <= T; t++) {
                String word = sc.next();

                boolean isPalindrome = true;
                int left = 0;
                int right = word.length() - 1;

                while (left < right) {
                    if (word.charAt(left) != word.charAt(right)) {
                        isPalindrome = false;
                        break;
                    }
                    left++;
                    right--;
                }
                System.out.println("#" + t + " " + (isPalindrome ? 1 : 0));
            }
        }
    }
}
