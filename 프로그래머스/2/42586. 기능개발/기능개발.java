// [시간복잡도] N <= 100 -> O(N^3) 까지 가능
// [아이디어] 걸리는 시간 큐에 넣고 빼기

import java.util.*;
class Solution {
    public int[] solution(int[] progresses, int[] speeds) {
        Queue<Integer> q = new ArrayDeque<>();
        for (int i = 0; i < progresses.length; i++) {
            int days = (100 - progresses[i] + speeds[i] - 1) / speeds[i];
            q.offer(days);
        }
        
        List<Integer> result = new ArrayList<>();
        while (!q.isEmpty()) {
            int first = q.poll();
            int count = 1;
            while (!q.isEmpty() && q.peek() <= first) { q.poll(); count++; }
            result.add(count);
        }
        
        return result.stream().mapToInt(Integer::intValue).toArray();
    }
}