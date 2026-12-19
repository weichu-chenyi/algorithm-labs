import java.util.*;
public class S02 {
    static int[][] distances(int[][] grid,int[][] sources) {
        int n=grid.length,m=n==0?0:grid[0].length;
        int[][] d=new int[n][m];
        for(int[] row:d)Arrays.fill(row,-1);
        int[] q=new int[Math.multiplyExact(n,m)];
        int h=0,t=0;
        for(int[] s:sources) {
            int x=s[0],y=s[1];
            if(grid[x][y]!=0)throw new IllegalArgumentException();
            if(d[x][y]<0) {
                d[x][y]=0;
                q[t++]=x*m+y;
            }
        }
        int[] dx= {
            -1,1,0,0
        },dy= {
            0,0,-1,1
        };
        while(h<t) {
            int u=q[h++],x=u/m,y=u%m;
            for(int k=0;k<4;k++) {
                int xx=x+dx[k],yy=y+dy[k];
                if(xx>=0&&xx<n&&yy>=0&&yy<m&&grid[xx][yy]==0&&d[xx][yy]<0) {
                    d[xx][yy]=d[x][y]+1;
                    q[t++]=xx*m+yy;
                }
            }
        }
        return d;
    }
    static int area(int[][] d) {
        int ans=0;
        for(int[] row:d)for(int x:row)if(x>=0)ans++;
        return ans;
    }
    public static void main(String[] args) throws Exception {
        int[][] d=distances(new int[][] {
            {
                0,1
            }, {
                0,0
            }
        },new int[][] {
            {
                0,0
            }
        });
        System.out.println(d[1][1]+" "+area(d));
    }
}
