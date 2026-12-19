public class S04 {
    static int longest(int[][] a) {
        if(a.length==0)return 0;
        int[][] memo=new int[a.length][a[0].length];
        int ans=0;
        for(int i=0;i<a.length;i++)for(int j=0;j<a[0].length;j++)ans=Math.max(ans,dfs(a,memo,i,j));
        return ans;
    }
    private static int dfs(int[][] a,int[][] memo,int x,int y) {
        if(memo[x][y]>0)return memo[x][y];
        int best=1;
        int[] dx= {
            -1,1,0,0
        },dy= {
            0,0,-1,1
        };
        for(int k=0;k<4;k++) {
            int xx=x+dx[k],yy=y+dy[k];
            if(xx>=0&&xx<a.length&&yy>=0&&yy<a[0].length&&a[xx][yy]>a[x][y])best=Math.max(best,1+dfs(a,memo,xx,yy));
        }
        return memo[x][y]=best;
    }
    public static void main(String[] args) throws Exception {
        System.out.println(longest(new int[][] {
            {
                9,9,4
            }, {
                6,6,8
            }, {
                2,1,1
            }
        }));
    }
}
