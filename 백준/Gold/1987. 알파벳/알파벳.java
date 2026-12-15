import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.HashSet;
import java.util.StringTokenizer;

public class Main { // 알파벳 https://acmicpc.net/problem/1987
    static int answer = 1;
    static boolean[] visited;
    static char[][] board;
    // 위, 아래, 왼, 오
    static int[] dx = {-1, 1, 0, 0};
    static int[] dy = {0, 0, -1, 1};
    static int R;
    static int C;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        R = Integer.parseInt(st.nextToken());
        C = Integer.parseInt(st.nextToken());
        board = new char[R][C];
        visited = new boolean[26]; // 알파벳 중복 확인 배열
        for(int i = 0; i < R; i++){
            String str = br.readLine();
            for(int j = 0; j<str.length(); j++){
                board[i][j] = str.charAt(j);
            }
        }
        dfs(0,0, 1);
        System.out.println(answer);
    }

    // 처음에는 BFS로 구현하다가 알파벳 중복확인처리가 굉장히 곤란해져서 DFS를 사용하게 되었다. 백트래킹을 활용해서 처리해서 풀어보자.
    static void dfs(int i, int j, int count){
        if(count == 26){
            answer = Math.max(answer, count);
            return;
        }
        visited[board[i][j] - 'A'] = true;
        for(int k = 0; k < 4; k++){
            int lx =  i + dx[k];
            int ly = j + dy[k];
            if(lx >= 0 && ly >= 0 && lx < R && ly < C && !visited[board[lx][ly] - 'A']){
                visited[board[lx][ly] - 'A'] = true; // 해당 알파벳을 이미 거친 것
                count++;
                answer = Math.max(answer, count);
                dfs(lx,ly,count);
                visited[board[lx][ly] - 'A'] = false;
                count--;
            }
        }
    }
}
