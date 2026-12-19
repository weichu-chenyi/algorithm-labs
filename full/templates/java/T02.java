import java.util.*;
public class T02 {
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
    static int[] matches(String text,String pattern) {
        if(pattern.isEmpty()) {
            int[] result=new int[text.length()+1];
            for(int i=0;i<result.length;i++)result[i]=i;
            return result;
        }
        int[] pi=prefix(pattern),positions=new int[text.length()];
        int j=0,size=0;
        for(int i=0;i<text.length();i++) {
            while(j>0&&text.charAt(i)!=pattern.charAt(j))j=pi[j-1];
            if(text.charAt(i)==pattern.charAt(j))j++;
            if(j==pattern.length()) {
                positions[size++]=i-pattern.length()+1;
                // 保留最长 border，继续查找可能重叠的下一次命中。
                j=pi[j-1];
            }
        }
        return Arrays.copyOf(positions,size);
    }
    public static void main(String[] args) throws Exception {
        System.out.println(Arrays.toString(matches("aaaaa","aaa")));
    }
}
