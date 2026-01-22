import java.math.*;
import java.util.*;
// no.24397
public class D4_DivideAfterInvolution {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();

        for (int t = 1; t <= T; t++) {
            long x = sc.nextLong();
            long y = sc.nextLong();
            long z = sc.nextLong();

            BigInteger X = BigInteger.valueOf(x);
            BigInteger Y = BigInteger.valueOf(y);
            BigInteger Z = BigInteger.valueOf(z);

            // 1. 소수점 앞 3자리 계산을 위한 나머지
            // (X^Y / Z) % 1000 을 구하기 위해 X^Y % (1000 * Z) 를 계산
            BigInteger modForInt = Z.multiply(BigInteger.valueOf(1000));
            BigInteger remForInt = X.modPow(Y, modForInt);
            long intPart = remForInt.divide(Z).longValue() % 1000;

            // 2. 소수점 뒤 3자리 계산
            // floor( (X^Y * 1000) / Z ) % 1000
            // 오버플로우 방지를 위해 (X^Y % (Z * 1000)) * 1000 / Z 방식을 사용
            long decimalPart = remForInt.multiply(BigInteger.valueOf(1000)).divide(Z).longValue() % 1000;

            System.out.printf("%03d.%03d\n", intPart, decimalPart);
        }        
    }
}
