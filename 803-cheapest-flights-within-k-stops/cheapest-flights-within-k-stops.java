class pair{
    int city,stops,cost;
    pair(int city,int stops,int cost){
        this.city=city;
        this.stops=stops;
        this.cost=cost;
    }
    }
    class Solution {
    public int findCheapestPrice(int n, int[][] flights, int src, int dst, int k) {
        ArrayList<ArrayList<int[]>> adj=new ArrayList<>();
        for(int i=0;i<n;i++){
            adj.add(new ArrayList<>());
        }
        for(int[] f:flights){
            adj.get(f[0]).add(new int[]{f[1],f[2]});
        }
        int[][] dist=new int[k+2][n];
        for(int[] i: dist){
            Arrays.fill(i,(int)1e9);
        }
        dist[0][src]=0;
        Queue<pair> q=new LinkedList<>();
        q.add(new pair(src,0,0));

        while(!q.isEmpty()){
            pair p=q.poll();
            int city=p.city;
            int stops=p.stops;
            int cost=p.cost;

            if(stops==k+1)continue;
            for(int[] it:adj.get(city)){
                int adjCity=it[0];
                int price=it[1];

                int newCost=price+cost;
                int newStops=stops+1;

                if(newCost<dist[newStops][adjCity]){
                    dist[newStops][adjCity]=newCost;
                    q.add(new pair(adjCity,newStops,newCost));
                }
            }
        }
         int ans = (int)1e9;

        for (int i = 0; i <= k + 1; i++) {
            ans = Math.min(ans, dist[i][dst]);
        }

        return ans == (int)1e9 ? -1 : ans;
    }
}