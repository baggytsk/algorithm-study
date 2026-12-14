// 시간복잡도 : N ≤ 10^6 → O(N) or O(N log N)
// 아이디어 : 스택, 직전 값과 다를 때만 push

import java.util.*;

public class Solution {
    public int[] solution(int []arr) {
        int[] result = new int[arr.length];
        int idx = 0;

        for (int n : arr) {
            if (idx == 0 || result[idx - 1] != n) {
                result[idx++] = n;
            }
        }

        return Arrays.copyOf(result, idx);
    }
}