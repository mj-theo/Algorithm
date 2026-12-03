import java.io.*;

public class Main{
    static StringBuilder sb = new StringBuilder();
    static int N;
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        N = Integer.parseInt(br.readLine());
        for(int i = 2;i<10;i++){
            if(isPrime(i)){
                dfs(1,i);
            }
        }
        System.out.print(sb.toString());
    }
    
    static void dfs(int jalitsu, int num){
        if(jalitsu==N){
            sb.append(num + "\n");
            return;
        }
        for(int digit = 0;digit<10;digit++){
            int n = (num*10)+digit;
            if(isPrime(n)){
                dfs(jalitsu+1,n);
            }
        }
    }
    
    static boolean isPrime(int num){
        if(num<2) return false;
        for(int i = 2;i<=num/i;i++){
            if(num%i==0){
                return false;
            }
        }
        return true;
    }
}