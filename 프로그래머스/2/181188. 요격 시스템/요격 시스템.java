import java.util.*;

class Solution {
    public int solution(int[][] targets) {
        
        // 겹치는 구간을 구해야함.
        // 어떻게?
        
        Arrays.sort(targets, (a,b)-> {
            if(a[0]==b[0]) {
                return a[1]-b[1];
            } else {
                return a[1]-b[1];
            }
        });
        
        int start = targets[0][0];
        int end = targets[0][1];
        int answer = 1;
        for(int[] arr :targets) {
            if(end <= arr[0]) {
                answer++;
                end = arr[1];
                //System.out.print("end " + end+"\n");
            }
        }
        
        
        
        return answer;
    }
}