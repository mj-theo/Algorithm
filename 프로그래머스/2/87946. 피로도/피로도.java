class Solution {
    static int answer;
    static boolean[] visited;
    public int solution(int k, int[][] dungeons) {
        answer = -1;
        visited = new boolean[dungeons.length];
        dfs(dungeons, k, 0);
        return answer;
    }
    
    private void dfs(int[][] dungeons, int total, int count){
        for(int i = 0;i<dungeons.length;i++){
            if(!visited[i] && total >= dungeons[i][0]){
                    visited[i] = true;
                    count++;
                    dfs(dungeons, total-dungeons[i][1], count);
                    answer = Math.max(answer, count);
                    visited[i] = false;
                    count--;
            }
        }
    }
}