import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int t = Integer.parseInt(br.readLine().trim());
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < t; i++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            int x1 = Integer.parseInt(st.nextToken());
            int y1 = Integer.parseInt(st.nextToken());
            int r1 = Integer.parseInt(st.nextToken());
            int x2 = Integer.parseInt(st.nextToken());
            int y2 = Integer.parseInt(st.nextToken());
            int r2 = Integer.parseInt(st.nextToken());

            long dx = x2 - x1;
            long dy = y2 - y1;
            long distSq = dx * dx + dy * dy;

            long sumR = r1 + r2;
            long sumRSq = sumR * sumR;

            long diffR = Math.abs(r1 - r2);
            long diffRSq = diffR * diffR;

            int answer;
            if (distSq == 0 && r1 == r2) {
                answer = -1;
            } else if (distSq > sumRSq || distSq < diffRSq) {
                answer = 0;
            } else if (distSq == sumRSq || distSq == diffRSq) {
                answer = 1;
            } else {
                answer = 2;
            }

            sb.append(answer).append('\n');
        }

        System.out.print(sb);
    }
}