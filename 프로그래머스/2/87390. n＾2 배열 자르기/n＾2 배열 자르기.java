import java.util.*;

class Solution {
    public int[] solution(int n, long left, long right) {
        long longN = n;
        
        List<Integer> list = new ArrayList<>();
        int startH = (int)((left)/longN);
        int startR = (int)((left)%longN);
        int endH = (int)((right)/longN);
        int endR = (int)((right)%longN);
        
        for (int i = startH; i <= endH; i++) {

            int start = (i == startH) ? startR : 0;
            int end = (i == endH) ? endR : n - 1;

            for (int j = start; j <= end; j++) {
                list.add(Math.max(i,j)+1);
            }
        }
        
        
        int[] answer = new int[list.size()];
        for(int i=0; i<answer.length; i++) {
            answer[i] = list.get(i);
        }
        return answer;
    }
}