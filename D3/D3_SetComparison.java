import java.util.*;
// no.24420
public class D3_SetComparison {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int T = sc.nextInt();

            for (int t = 1; t <= T; t++) {
                int sizeA = sc.nextInt();
                int sizeB = sc.nextInt();

                Set<Integer> setA = new HashSet<>();
                Set<Integer> setB = new HashSet<>();

                for (int i = 0; i < sizeA; i++) {
                    setA.add(sc.nextInt());
                }
                for (int i = 0; i < sizeB; i++) {
                    setB.add(sc.nextInt());
                }

                boolean aContainsB = setA.containsAll(setB);
                boolean bContainsA = setB.containsAll(setA);

                if (aContainsB && bContainsA) {
                    System.out.println("=");
                } else if (bContainsA) {
                    System.out.println("<");
                } else if (aContainsB) {
                    System.out.println(">");
                } else {
                    System.out.println("?");
                }
            }
        }
    }
}
