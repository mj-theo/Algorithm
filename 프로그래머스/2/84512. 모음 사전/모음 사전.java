class Solution {
    static final char[] VOWELS = {'A','E','I','O','U'};
    static int count = 0;
    static boolean found = false;
    public int solution(String word) {
        dfs("", word);
        return count;
    }
    
    static void dfs(String str, String target){
        if(found){
            return;
        }
        
        if(!str.isEmpty()){
            count++;
            if(str.equals(target)){
                found = true;
                return;
            }
        }
        
        if(str.length()>=5){
            return;
        }
        
        for(char c : VOWELS){
            dfs(str + c, target);
        }
    }
}