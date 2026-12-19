import java.util.*;
public class D15 {
    static long count(long n) {
        if(n<0)return 0;
        char[] digits=Long.toString(n).toCharArray();
        long[] memo=new long[digits.length];
        Arrays.fill(memo,-1);
        return dfs(digits,0,true,memo);
    }
    private static long dfs(char[] d,int pos,boolean tight,long[] memo) {
        if(pos==d.length)return 1;
        if(!tight&&memo[pos]>=0)return memo[pos];
        int limit=tight?d[pos]-'0':9;
        long total=0;
        for(int x=0;x<=limit;x++)if(x!=4)total+=dfs(d,pos+1,tight&&x==limit,memo);
        if(!tight)memo[pos]=total;
        return total;
    }
    public static void main(String[] args) throws Exception {
        System.out.println(count(20));
    }
}
