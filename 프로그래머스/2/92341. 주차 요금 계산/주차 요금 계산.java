import java.util.*;

class Solution {
    public int[] solution(int[] fees, String[] records) {
        int freeTime = fees[0];
        int firstFee = fees[1];
        int perTime = fees[2];
        int perFee = fees[3];
        
        HashMap<String, Integer> map = new HashMap<>();
        HashMap<Integer, Integer> result = new HashMap<>();
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        Set<String> set = new HashSet<>();
        for(String data:records) {
            String[] arr = data.split(" ");
            String[] recordTime = arr[0].split(":");
            int time = Integer.parseInt(recordTime[0]) * 60 + Integer.parseInt(recordTime[1]);
            if(arr[2].equals("IN")) {
                map.put(arr[1], time);
            } else {
                int getTime = time - map.get(arr[1]);
                set.add(arr[1]);
                int num = Integer.parseInt(arr[1]);
                result.put(num, result.getOrDefault(num, 0) + getTime);
                map.remove(arr[1]);
            }
        }
        
        for(String data:map.keySet()) {
            int noOutTime = 23*60 + 59;
            set.add(data);
            int num = Integer.parseInt(data);
            result.put(num, result.getOrDefault(num, 0) + (noOutTime - map.get(data)));
        }
        
        for(String data:set) {
            pq.add(Integer.parseInt(data));
        }
        
        int[] answer = new int[pq.size()];
        for(int i=0; i<answer.length; i++) {
            int payTime = result.get(pq.poll());
            if(payTime <= freeTime) {
                answer[i] = firstFee;
            } else {
                if((payTime-freeTime)%perTime == 0) {       
                    answer[i] = firstFee + ((payTime-freeTime)/perTime) * perFee;
                } else {
                    answer[i] = firstFee + ((payTime-freeTime)/perTime + 1) * perFee;
                }
            }
        }
        
        return answer;
    }
}