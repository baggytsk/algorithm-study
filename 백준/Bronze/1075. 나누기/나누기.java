import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        long n = Long.parseLong(br.readLine().trim());
        int f = Integer.parseInt(br.readLine().trim());

        long base = (n / 100) * 100;
        int answer = 0;

        for (int i = 0; i < 100; i++) {
            if ((base + i) % f == 0) {
                answer = i;
                break;
            }
        }

        System.out.printf("%02d%n", answer);
    }
}