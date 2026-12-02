class Solution {
    public int solution(int[] diffs, int[] times, long limit) {
        int max = 0;
        int n = diffs.length;
        for(int i = 0;i<n;i++){
            if(max<diffs[i]){
                max = diffs[i];
            }
        }
        int start = 1; // 최소 레벨
        int end = max; // 최대 레벨
        int answer = max;
        while(start<=end){
            long total = 0; // 0번째 퍼즐은 lv1 고정이므로 항상 틀리지 않는다
            int mid = (start+end)/2;
            for(int i = 0;i<n;i++){
                if(mid<diffs[i]){
                    total += ((long)times[i] + times[i-1]) * (diffs[i] - mid) + times[i];
                }else{
                    total += times[i];
                }
            }
            if(total>limit){ // 시간을 초과한 경우 숙련도 올리기
                start = mid+1;
            }else{
                answer = Math.min(mid,answer);
                end = mid-1; // 시간을 초과하지 않은 경우 숙련도 낮추기
            }
        }
        return answer;
    }
}