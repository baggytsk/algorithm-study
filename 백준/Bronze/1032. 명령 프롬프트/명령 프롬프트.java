import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine().trim());
        String[] files = new String[n];

        for (int i = 0; i < n; i++) {
            files[i] = br.readLine().trim();
        }

        int len = files[0].length();
        StringBuilder sb = new StringBuilder(len);

        for (int i = 0; i < len; i++) {
            char target = files[0].charAt(i);
            boolean isSame = true;

            for (int j = 1; j < n; j++) {
                if (files[j].charAt(i) != target) {
                    isSame = false;
                    break;
                }
            }

            sb.append(isSame ? target : '?');
        }

        System.out.println(sb);
    }
}