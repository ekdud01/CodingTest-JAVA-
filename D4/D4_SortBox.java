import java.io.*;
import java.util.*;
// no.20936
public class D4_SortBox {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int T = Integer.parseInt(br.readLine().trim());

        while (T-- > 0) {
            int N = Integer.parseInt(br.readLine().trim());
            int[] boxAt = new int[N + 2];
            int[] posOf = new int[N + 1]; // 상자의 위치를 기록하는 배열

            StringTokenizer st = new StringTokenizer(br.readLine());
            for (int i = 1; i <= N; i++) {
                boxAt[i] = Integer.parseInt(st.nextToken());
                posOf[boxAt[i]] = i;
            }
            
            boxAt[N + 1] = 0; // 빈 칸 표시
            int emptyPos = N + 1;

            List<Integer> moves = new ArrayList<>();

            while (true) {
                int nextMovePos = -1;

                if (emptyPos <= N) {
                    // 1. 빈 칸이 1~N번일 때: 해당 번호의 상자를 찾아서 옮김
                    nextMovePos = posOf[emptyPos];
                } else {
                    // 2. 빈 칸이 N+1번일 때: 제자리에 없는 상자 중 '번호'가 가장 큰 상자를 찾음
                    for (int v = N; v >= 1; v--) {
                        if (posOf[v] != v) {
                            nextMovePos = posOf[v];
                            break;
                        }
                    }
                }

                // 더 이상 옮길 상자가 없으면 종료
                if (nextMovePos == -1) break;

                // 이동 기록
                moves.add(nextMovePos);

                // 상태 업데이트
                int movedBox = boxAt[nextMovePos];
                boxAt[emptyPos] = movedBox;
                posOf[movedBox] = emptyPos;
                
                boxAt[nextMovePos] = 0;
                emptyPos = nextMovePos;
            }

            // 결과 출력
            System.out.println(moves.size());
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < moves.size(); i++) {
                sb.append(moves.get(i));
                if (i < moves.size() - 1) sb.append(" ");
            }
            System.out.println(sb.toString());
        }
    }
}