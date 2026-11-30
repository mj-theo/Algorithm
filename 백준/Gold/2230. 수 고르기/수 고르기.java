import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

public class Main { // 수 고르기 https://acmicpc.net/problem/2230
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());
        long[] arr = new long[N];
        for(int i = 0; i < N; i++){
            arr[i] = Long.parseLong(br.readLine());
        }
        int start = 0;
        int end = 1;
        long answer = Long.MAX_VALUE;
        Arrays.sort(arr);
        while(start<=end && end<N){
            long diff = arr[end] - arr[start];
            if(diff==M){
                answer = diff;
                break;
            }else if(diff>M){
                answer = Math.min(answer, diff);
                start++;
            }else if(diff<M){
                end++;
            }
        }
        System.out.println(answer);
    }
}
