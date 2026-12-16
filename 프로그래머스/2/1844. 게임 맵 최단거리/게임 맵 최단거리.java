import java.util.*;

class Solution {
    static int[] dx = {-1,1,0,0};
    static int[] dy = {0,0,-1,1};
    static int answer = Integer.MAX_VALUE;
    static boolean[][] visited;
    static boolean isExist = false;
    public int solution(int[][] maps) {
        visited = new boolean[maps.length][maps[0].length];
        bfs(maps);
        if(!isExist){
            answer = -1;
        }
        return answer;
    }
    
    private static void bfs(int[][] maps){
        ArrayDeque<Location> queue = new ArrayDeque<>();
        queue.offer(new Location(0,0,1));
        visited[0][0] = true;
        while(!queue.isEmpty()){
            Location cur = queue.poll();
            if(cur.x==maps.length-1 && cur.y==maps[cur.x].length-1){
                answer = cur.count;
                isExist = true;
                return;
            }
            for(int i = 0;i<4;i++){
                int lx = cur.x + dx[i];
                int ly = cur.y + dy[i];
                if(lx>=0 && ly>=0 && lx<maps.length && ly<maps[cur.x].length && maps[lx][ly]==1 && !visited[lx][ly]){
                    visited[lx][ly] = true;
                    queue.offer(new Location(lx,ly,cur.count+1));
                }
            }
        }
    }
    
    private static class Location{
        int x;
        int y;
        int count;
        Location(int x, int y, int count){
            this.x = x;
            this.y = y;
            this.count = count;
        }
    }
}