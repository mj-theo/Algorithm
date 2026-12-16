import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.StringTokenizer;

public class Main { // 미로 탐색 https://acmicpc.net/problem/2178
    static int[][] maze;
    static int N;
    static int M;
    static int answer = Integer.MAX_VALUE;
    static boolean[][] visited;
    static int[] dx = {-1, 1, 0, 0};
    static int[] dy = {0, 0, -1, 1};
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        N = Integer.parseInt(st.nextToken());
        M = Integer.parseInt(st.nextToken());
        maze = new int[N+1][M+1];
        visited = new boolean[N+1][M+1];
        for(int i=1;i<=N;i++){
            String numbers = br.readLine();
            for(int j=1;j<=M;j++){
                maze[i][j] = Integer.parseInt(numbers.substring(j-1,j));
            }
        }
        bfs();
        System.out.print(answer);
    }

    private static void bfs(){
        ArrayDeque<Location> queue = new ArrayDeque<>();
        queue.offer(new Location(1,1,1));
        visited[1][1] = true;
        while(!queue.isEmpty()){
            Location cur = queue.poll();
            if(cur.x==N&&cur.y==M){
                answer = Math.min(answer,cur.cnt);
                continue;
            }
            for(int i=0;i<4;i++){
                int lx = cur.x + dx[i];
                int ly = cur.y + dy[i];
                if(lx>=1 && ly>=1 && lx<=N && ly<=M){
                    if(!visited[lx][ly] && maze[lx][ly]==1){
                        visited[lx][ly] = true;
                        queue.offer(new Location(lx,ly,cur.cnt + 1));
                    }
                }
            }
        }
    }

    private static class Location{
        int x;
        int y;
        int cnt;
        public Location(int x, int y, int cnt){
            this.x = x;
            this.y = y;
            this.cnt = cnt;
        }
    }
}
