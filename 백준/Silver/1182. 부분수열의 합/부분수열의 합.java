import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main { // 부분수열의 합 https://acmicpc.net/problem/1182
    static int count = 0;
    static int N;
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        N = Integer.parseInt(st.nextToken());
        int S = Integer.parseInt(st.nextToken());
        st = new StringTokenizer(br.readLine());
        int[] arr = new int[N];
        for(int i=0;i<N;i++){
            arr[i] = Integer.parseInt(st.nextToken());
        }
        // 합이 S가 되는 부분수열의 개수 구하기.
        dfs(arr,0,0,S);
        System.out.println(count);
    }

    static void dfs(int[] arr, int cur, int sum, int target){
        if(cur>=N){
            return;
        }

        if(target==sum+arr[cur]){
            count++;
        }
        // 선택 or 선택X 경우
        dfs(arr,cur+1,sum+arr[cur],target); // 선택
        dfs(arr,cur+1,sum,target); // 선택X
    }
}
