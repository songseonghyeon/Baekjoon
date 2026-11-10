class Solution {
    public int solution(int storey) {
        int answer = 0;
        while(storey != 0) {
            int namo = storey % 10;
            storey = storey/10;
            if(namo < 5) {
                answer += namo;
            } else if(namo > 5){
                answer += 10-namo;
                storey++;
            } else {
                if(storey % 10 >= 5) {
                    answer += 10-namo;
                    storey++;
                } else {
                    answer += namo;
                }
            }
        } 
        
        return answer;
    }
}