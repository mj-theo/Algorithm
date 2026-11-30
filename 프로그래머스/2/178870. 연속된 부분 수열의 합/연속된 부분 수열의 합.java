class Solution {
    public int[] solution(int[] sequence, int k) {
        int[] answer = new int[2];
        int start = 0;
        int end = 0;
        int sum = sequence[0];
        int minLen = Integer.MAX_VALUE;
        int n = sequence.length;
        while(start<=end && end<n){
            if(sum==k){
                int diff = end - start + 1;
                if(minLen>diff || (minLen==diff && start<answer[0])){
                    minLen = diff;
                    answer[0] = start;
                    answer[1] = end;
                }
                sum -= sequence[start++];
            }else if(sum<k){
                end++;
                if(end<n){
                    sum += sequence[end];
                }
            }else if(sum>k){
                sum -= sequence[start++];
            }
        }
        return answer;
    }
}