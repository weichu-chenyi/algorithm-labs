import java.util.*;
public class T01 {
    static int[] prefix(String s) {
        int[] pi=new int[s.length()];
        for(int i=1;i<s.length();i++) {
            // j 是已匹配长度，不是末尾下标；失配沿更短 border 回退。
            int j=pi[i-1];
            while(j>0&&s.charAt(i)!=s.charAt(j))j=pi[j-1];
            if(s.charAt(i)==s.charAt(j))j++;
            pi[i]=j;
        }
        return pi;
    }
    public static void main(String[] args) throws Exception {
        System.out.println(Arrays.toString(prefix("ababa")));
    }
}
