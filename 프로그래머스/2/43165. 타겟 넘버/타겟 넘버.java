class Solution {
    static int answer = 0;
    public int solution(int[] numbers, int target) {
        dfs(0, numbers, target, 0);
        return answer;
    }
    
    private static void dfs(int index, int[] numbers, int target, int result){
        if(result == target && index==numbers.length){
            answer++;
            return;
        }
        if(index>=numbers.length){
            return;
        }
        int sum = result + numbers[index];
        int minus = result - numbers[index];
        dfs(index+1, numbers, target, sum);
        dfs(index+1, numbers, target, minus);
    }
}