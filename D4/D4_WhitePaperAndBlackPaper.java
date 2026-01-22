import java.util.*;
// no.21426
public class D4_WhitePaperAndBlackPaper {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();

        while (T-- > 0) {
            long x1 = sc.nextLong();
            long y1 = sc.nextLong();
            long x2 = sc.nextLong();
            long y2 = sc.nextLong();

            long x3 = sc.nextLong();
            long y3 = sc.nextLong();
            long x4 = sc.nextLong();
            long y4 = sc.nextLong();

            long x5 = sc.nextLong();
            long y5 = sc.nextLong();
            long x6 = sc.nextLong();
            long y6 = sc.nextLong();

            if (isVisible(x1, y1, x2, y2, x3, y3, x4, y4, x5, y5, x6, y6)) {
                System.out.println("YES");
            } else {
                System.out.println("NO");
            }
        }
    }
    private static boolean isVisible(long x1, long y1, long x2, long y2,
                                         long x3, long y3, long x4, long y4,
                                         long x5, long y5, long x6, long y6) {
        long ix1 = Math.max(x1, x3);
        long iy1 = Math.max(y1, y3);
        long ix2 = Math.min(x2, x4);
        long iy2 = Math.min(y2, y4);

        long jx1 = Math.max(x1, x5);
        long jy1 = Math.max(y1, y5);
        long jx2 = Math.min(x2, x6);
        long jy2 = Math.min(y2, y6);

        if (ix1 <= x1 && iy1 <= y1 && ix2 >= x2 && iy2 >= y2) {
            return false;
        }
        if (jx1 <= x1 && jy1 <= y1 && jx2 >= x2 && jy2 >= y2) {
            return false;
        }
        if (ix1 <= x1 && ix2 >= x2 && jx1 <= x1 && jx2 >= x2) {
            if (iy1 <= y1 && iy2 >= jy1 && jy2 >= y2) {
                return false;
            }
            if (jy1 <= y1 && jy2 >= iy1 && iy2 >= y2) {
                return false;
            }
        }
        if (iy1 <= y1 && iy2 >= y2 && jy1 <= y1 && jy2 >= y2) {
            if (ix1 <= x1 && ix2 >= jx1 && jx2 >= x2) {
                return false;
            }
            if (jx1 <= x1 && jx2 >= ix1 && ix2 >= x2) {
                return false;
            }
        }
        return true;
    }
}
