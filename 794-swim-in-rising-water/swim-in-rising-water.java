class pair{
    int time;
    int row;
    int col;
    pair(int time,int row,int col){
        this.time=time;
        this.row=row;
        this.col=col;
    }
}
class Solution {
    public int swimInWater(int[][] grid) {
        int n=grid.length;
        boolean[][] vis=new boolean[n][n];
        PriorityQueue<pair> pq=new PriorityQueue<>(
            (a,b)->a.time-b.time
        );

        pq.add(new pair(grid[0][0],0,0));
        int[] delrow={-1,0,1,0};
        int[] delcol={0,1,0,-1};
        vis[0][0]=true;
        while(!pq.isEmpty()){
            pair p=pq.poll();
            int time=p.time;
            int row=p.row;
            int col=p.col;

            if(row==n-1 && col==n-1)return time;
            for(int i=0;i<4;i++){
                int nr=row+delrow[i];
                int nc=col+delcol[i];

                if(nr>=0 && nr<n && nc>=0 && nc<n && vis[nr][nc]==false){
                    vis[nr][nc]=true;
                    int newTime=Math.max(time,grid[nr][nc]);
                    pq.add(new pair(newTime,nr,nc));
                }
            }
        }
        return -1;
    }
}