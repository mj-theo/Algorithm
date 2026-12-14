import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

public class Main { // N과 M https://acmicpc.net/problem/15649
    static int N;
    static int M;
    static int[] arr;
    static int[] answer;
    static StringBuilder sb = new StringBuilder();
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        N = Integer.parseInt(st.nextToken());
        M = Integer.parseInt(st.nextToken());
        arr = new int[N];
        for(int i=0;i<N;i++){
            arr[i] = i+1;
        }
        answer = new int[M];
        boolean[] visited = new boolean[N];
        dfs(answer,0, visited);
        System.out.println(sb);
    }

    static void dfs(int[] answer, int depth, boolean[] visited){
        if(depth==M){
            for(int i = 0; i<M;i++){
                sb.append(answer[i] + " ");
            }
            sb.append("\n");
            return;
        }
        for(int i=0;i<N;i++){
            if(!visited[i]){
                visited[i] = true;
                answer[depth] = arr[i];
                dfs(answer, depth+1, visited);
                visited[i] = false;
            }
        }
    }
}
