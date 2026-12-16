import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.StringTokenizer;

public class Main { // 토마토 https://acmicpc.net/problem/7569
    static int[][][] box;
    static int N;
    static int M;
    static int H;
    static int answer = 0;
    static int unRottenTomato = 0;
    static int[] dx = {-1, 1, 0, 0, 0, 0};
    static int[] dy = {0, 0, -1, 1, 0, 0};
    static int[] dz = {0, 0, 0, 0, -1, 1};

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        ArrayDeque<Location> queue = new ArrayDeque<>();
        M = Integer.parseInt(st.nextToken());
        N = Integer.parseInt(st.nextToken());
        H = Integer.parseInt(st.nextToken());
        box = new int[H][N][M];
        unRottenTomato = 0;
        for(int i=0;i<H;i++){
            for(int j=0;j<N;j++){
                st = new StringTokenizer(br.readLine());
                for(int k=0;k<M;k++){
                    int val = Integer.parseInt(st.nextToken());
                    box[i][j][k] = val;
                    if(val == 1){
                        queue.offer(new Location(i,j,k));
                    }else if(val == 0){
                        unRottenTomato++;
                    }
                }
            }
        }
        if(unRottenTomato==0){
            answer = 0;
        }else{
            bfs(queue);
            if(unRottenTomato!=0){
                answer = -1;
            }
        }
        System.out.print(answer);
    }

    private static void bfs(ArrayDeque<Location> queue){
        while(!queue.isEmpty()){
            int size = queue.size(); // 큐 사이즈만큼만 돌기
            boolean isExist = false; // 전파가능한 상황이 여전히 있는지
            for(int i=0;i<size;i++){
                Location cur = queue.poll();
                for(int j=0;j<6;j++){
                    int lx = cur.x + dx[j];
                    int ly = cur.y + dy[j];
                    int lz = cur.z + dz[j];
                    if(lx>=0 && ly>=0 && lz>=0 && lx<N && ly<M && lz<H && box[lz][lx][ly]==0){
                        box[lz][lx][ly] = 1;
                        unRottenTomato--;
                        isExist = true;
                        queue.offer(new Location(lz,lx,ly));
                    }
                }
            }
            if(isExist){
                answer++;
            }
        }
    }

    private static class Location{
        int z;
        int x;
        int y;
        public Location(int z, int x, int y){
            this.z = z;
            this.x = x;
            this.y = y;
        }
    }
}
