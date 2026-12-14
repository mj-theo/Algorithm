import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main { // N-Queen https://acmicpc.net/problem/9663
    static int[][] board;
    static int answer;
    static int n;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        n = Integer.parseInt(br.readLine());
        board = new int[n][n];
        dfs(0);
        System.out.print(answer);
    }

    static void dfs(int depth) {
        if (depth == n) { // 체스판의 끝자락까지 왔으므로 성립완료
            answer++;
            return;
        }
        for (int i=0; i<n; i++){
            if(check(i,depth)){
                board[i][depth] = 1;
                dfs(depth+1);
                board[i][depth] = 0;
            }
        }
    }

    static boolean check(int x, int y) {
        // 가로 확인
        for(int j=0;j<y;j++){
            if(board[x][j]==1){
                return false;
            }
        }

        // 왼쪽 위 대각선
        for(int j=x-1,k=y-1;j>=0 && k>=0; j--,k--){
            if(board[j][k]==1){
                return false;
            }
        }

        // 왼쪽 아래 대각선
        for(int j=x+1,k=y-1;j<n && k>=0; j++,k--){
            if(board[j][k]==1){
                return false;
            }
        }
        return true;
    }
}
