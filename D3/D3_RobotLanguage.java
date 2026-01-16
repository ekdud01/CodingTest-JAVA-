import java.util.*;
// no.24001
public class D3_RobotLanguage {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int T = sc.nextInt();

            for (int t = 1; t <= T; t++) {
                String S = sc.next();

                Set<Integer> positions = new HashSet<>();
                positions.add(0);

                int maxDist = 0;

                for (int i = 0; i < S.length(); i++) {
                    char c = S.charAt(i);
                    Set<Integer> nextPositions = new HashSet<>();

                    for (int pos : positions) {
                        if (c == '?') {
                            nextPositions.add(pos - 1);
                            nextPositions.add(pos + 1);
                        } else if (c == 'R') {
                            nextPositions.add(pos + 1);
                        } else if (c == 'L') {
                            nextPositions.add(pos - 1);
                        }
                    }
                    positions = nextPositions;

                    for (int pos : positions) {
                        maxDist = Math.max(maxDist, Math.abs(pos));
                    }
                }
                System.out.println(maxDist);
            }
        }
    }
}
