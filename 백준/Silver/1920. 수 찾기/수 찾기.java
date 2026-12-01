import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

public class Main { // 수 찾기 https://acmicpc.net/problem/1920
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int N = Integer.parseInt(br.readLine());
        int[] arr = new int[N];
        StringTokenizer st = new StringTokenizer(br.readLine());
        for(int i=0;i<N;i++){
            arr[i] = Integer.parseInt(st.nextToken());
        }
        int M = Integer.parseInt(br.readLine());
        st = new StringTokenizer(br.readLine());
        Arrays.sort(arr);
        for(int i=0;i<M;i++){
            int num = Integer.parseInt(st.nextToken());
            boolean isExist = binarySearch(arr, 0, N-1, num);
            if(isExist){
                System.out.println(1);
            }else{
                System.out.println(0);
            }
        }
    }

    public static boolean binarySearch(int[] arr, int start, int end, int target){ // 이분탐색 메서드
        int mid = (start+end)/2;
        if(start>end){
            return false;
        }
        if(target==arr[mid]){
            return true;
        }else if(target<arr[mid]){
            return binarySearch(arr, start, mid-1, target);
        }else if(target>arr[mid]){
            return binarySearch(arr, mid+1, end, target);
        }
        return false;
    }
}
