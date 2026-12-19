import java.util.*;
public class R07 {
    static int[] nextGreater(int[] a) {
        int n=a.length;
        int[] stack=new int[n],ans=new int[n];
        Arrays.fill(ans,-1);
        int top=0;
        for(int i=0;i<n;i++) {
            while(top>0&&a[stack[top-1]]<a[i])ans[stack[--top]]=i;
            stack[top++]=i;
        }
        return ans;
    }
    public static void main(String[] args) throws Exception {
        System.out.println(Arrays.toString(nextGreater(new int[] {
            2,2,3,1
        })));
    }
}
