class DisjointSet{
    List<Integer> rank=new ArrayList<>();
    List<Integer> parent=new ArrayList<>();
    List<Integer> size = new ArrayList<>();

    public DisjointSet(int n){
        for(int i=0;i<=n;i++){
            rank.add(0);
            size.add(1);
            parent.add(i);
        }
    }

    public int findUPar(int node){
        if(node==parent.get(node))return node;

        int ulp=findUPar(parent.get(node));
        parent.set(node,ulp);
        return parent.get(node);
    }

    public void unionRank(int u,int v){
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
    public void unionBySize(int u, int v) {
    int ulp_u = findUPar(u);
    int ulp_v = findUPar(v);

    if(ulp_u == ulp_v) return;

    if(size.get(ulp_u) < size.get(ulp_v)) {
        parent.set(ulp_u, ulp_v);
        size.set(ulp_v, size.get(ulp_v) + size.get(ulp_u));
    }
    else {
        parent.set(ulp_v, ulp_u);
        size.set(ulp_u, size.get(ulp_u) + size.get(ulp_v));
    }
}
}
class Solution {
    public int removeStones(int[][] stones) {
       int n=stones.length;
       DisjointSet ds=new DisjointSet(n);
       for(int i=0;i<n;i++){
        for(int j=i+1;j<n;j++){
            if(stones[i][0]==stones[j][0] || stones[i][1]==stones[j][1])ds.unionBySize(i,j);
        }
       } 
       int comp=0;
       for(int i=0;i<n;i++){
        if(ds.findUPar(i)==i)comp++;
       }
       return n-comp;
    }
}