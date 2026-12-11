import java.util.*;

class Solution {
    public int solution(int k, int[] tangerine) {
        int answer = 0;
        HashMap<Integer, Integer> map = new HashMap<>();
        for(int data:tangerine) {
            map.put(data, map.getOrDefault(data,0)+1);
        }
        
        int[] arr = new int[map.size()];
        
        int num = 0;
        for(int data:map.keySet()) {
            arr[num++] = map.get(data);
        }
        Arrays.sort(arr);
        for(int i=arr.length -1; i>=0; i--) {
            k -= arr[i];
            answer++;
            if(k <= 0) {
                break;
            }
        }
        
        
        
        return answer;
    }
}