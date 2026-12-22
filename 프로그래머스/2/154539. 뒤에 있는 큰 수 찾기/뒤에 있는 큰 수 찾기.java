import java.util.*;

class Solution {
    public int[] solution(int[] numbers) {
        List<Integer> list = new ArrayList<>();
        HashMap<Integer, Integer> map = new HashMap<>();
        int[] answer = new int[numbers.length];
        for(int i=0; i<numbers.length; i++) {
            map.put(i, numbers[i]);
            answer[i] = -1;
        }
        
        Deque<Integer> qu = new ArrayDeque<>();
        qu.push(0);
        for(int i=1; i<numbers.length; i++) {
            int len = qu.size();
            for(int j=0; j<len; j++) {
                int num = qu.peek();
                if(map.get(num) < numbers[i]) {
                    answer[num] = numbers[i];
                    qu.pop();
                } else {
                    break;
                }
            }
            qu.push(i);
        }

        return answer;
    }
}