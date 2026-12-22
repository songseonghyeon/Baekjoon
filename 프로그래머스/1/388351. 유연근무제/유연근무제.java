import java.util.*;
import java.io.*;
import java.lang.*;

class Solution {
    public int solution(int[] schedules, int[][] timelogs, int startday) {
        
        //1은 월요일, 2는 화요일, 3은 수요일, 4는 목요일, 5는 금요일, 6은 토요일, 7은 일요일
        
        HashMap<Integer, Integer> map = new HashMap<>();
        for(int i=0; i<schedules.length; i++) {
            map.put(i,0);
        }
        
        for(int i=0; i<schedules.length; i++) {
            int until_time = schedules[i];
            int hour = until_time / 100;
            int min = until_time % 100 + 10;
            if(min > 59) {
                hour += 1;
                min = min%10;
            }
            String result_min = String.valueOf(min).length()==1?"0"+min:String.valueOf(min);
            String result = (hour) + result_min;
            for(int data: timelogs[i]) {
                if(startday == 6 || startday==7) {
                    startday++;
                    if(startday > 7) {
                        startday = 1;
                    }
                    continue;
                }
                System.out.println(i + " " + schedules[i] + " " +data + " " + result);
                if(schedules[i] <= data && data <= Integer.parseInt(result)) {
                    map.put(i, map.get(i) + 1);
                } else if(data < schedules[i]){
                    map.put(i, map.get(i) + 1);
                }
                startday++;
            }
        }
        System.out.println(map);
        int count = 0;
        for(int data:map.keySet()) {
            if(map.get(data) == 5) {
                count++;
            }
        }
        
        return count;
    }
}