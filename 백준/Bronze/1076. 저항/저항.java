import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.Map;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        String[] colors = {
            "black", "brown", "red", "orange", "yellow",
            "green", "blue", "violet", "grey", "white"
        };

        Map<String, Integer> colorMap = new HashMap<>();
        for (int i = 0; i < colors.length; i++) {
            colorMap.put(colors[i], i);
        }

        String c1 = br.readLine().trim();
        String c2 = br.readLine().trim();
        String c3 = br.readLine().trim();

        int v1 = colorMap.get(c1);
        int v2 = colorMap.get(c2);
        int v3 = colorMap.get(c3);

        long base = v1 * 10L + v2;
        long multiplier = 1L;
        for (int i = 0; i < v3; i++) {
            multiplier *= 10L;
        }

        System.out.println(base * multiplier);
    }
}