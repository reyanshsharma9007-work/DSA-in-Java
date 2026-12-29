class DisjointSet{
    List<Integer> rank=new ArrayList<>();
    List<Integer> parent=new ArrayList<>();
    public DisjointSet(int n){
        for(int i=0;i<=n;i++){
            rank.add(0);
            parent.add(i);
        }
    }

    public int findUPar(int node){
        if(node==parent.get(node))return node;

        int ulp=findUPar(parent.get(node));
        parent.set(node,ulp);
        return parent.get(node);
    }

    public void union(int u,int v){
        int ulp_u=findUPar(u);
        int ulp_v=findUPar(v);

        if(ulp_u==ulp_v)return;
        if(rank.get(ulp_u)<rank.get(ulp_v))parent.set(ulp_u,ulp_v);
       else if(rank.get(ulp_u)>rank.get(ulp_v))parent.set(ulp_v,ulp_u);
       else{
        parent.set(ulp_v,ulp_u);
        int rankU=rank.get(ulp_u);
        rank.set(ulp_u,rankU+1);
       }
    }
}
class Solution {
    public int makeConnected(int n, int[][] connections) {
        DisjointSet ds=new DisjointSet(n);
        int cntExtra=0;
        int m=connections.length;
        for(int i=0;i<m;i++){
            int u=connections[i][0];
            int v=connections[i][1];
            if(ds.findUPar(u)==ds.findUPar(v))cntExtra++;
            else ds.union(u,v);
        }

        int cntC=0;
        for(int i=0;i<n;i++){
            if(ds.parent.get(i)==i)cntC++;
        }
        if(cntExtra>=cntC-1)return cntC-1;
        return -1;
    }
}