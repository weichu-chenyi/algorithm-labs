import java.util.*;
public class G17 {
    static int[] trail(int n,int[][] edges) {
        if(n<1)throw new IllegalArgumentException();
        int m=edges.length;
        int[] head=new int[n],next=new int[m],to=new int[m],in=new int[n],out=new int[n];
        Arrays.fill(head,-1);
        for(int i=0;i<m;i++) {
            int u=edges[i][0],v=edges[i][1];
            to[i]=v;
            next[i]=head[u];
            head[u]=i;
            out[u]++;
            in[v]++;
        }
        int start=-1,plus=0,minus=0;
        for(int u=0;u<n;u++) {
            int diff=out[u]-in[u];
            if(diff==1) {
                plus++;
                start=u;
            } else if(diff==-1)minus++;
            else if(diff!=0)return new int[0];
        }
        if(!((plus==0&&minus==0)||(plus==1&&minus==1)))return new int[0];
        if(start<0) {
            start=0;
            for(int u=0;u<n;u++)if(out[u]>0) {
                start=u;
                break;
            }
        }
        int[] stack=new int[m+1],path=new int[m+1];
        int top=0,size=0;
        stack[top++]=start;
        while(top>0) {
            int u=stack[top-1],e=head[u];
            if(e<0) {
                path[size++]=u;
                top--;
            } else {
                head[u]=next[e];
                stack[top++]=to[e];
            }
        }
        if(size!=m+1)return new int[0];
        for(int l=0,r=m;l<r;l++,r--) {
            int t=path[l];
            path[l]=path[r];
            path[r]=t;
        }
        return path;
    }
    public static void main(String[] args) throws Exception {
        System.out.println(Arrays.toString(trail(3,new int[][] {
            {
                0,1
            }, {
                1,2
            }, {
                2,0
            }
        })));
    }
}
