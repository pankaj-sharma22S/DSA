class Solution {
    
    public int makeConnected(int n, int[][] connections) {
        if(connections.length<n-1){
            return -1;
        }
        DisjointSet obj= new DisjointSet(n);
        for(int []edg:connections){
            int u=edg[0];
            int v=edg[1];
            obj.union(u,v);
        }
        int components=0;
        for(int i=0; i<n; i++){
            if(obj.find(i)==i){
                components++;
            }
        }
        return components-1;
    }
}
class DisjointSet {
    int[]parent;
    int[]rank;
    DisjointSet(int n){
        parent=new int[n];
        rank=new int[n];

         for (int i = 0; i < n; i++) {
            parent[i] = i;
            rank[i] = 0;
        }
    }
    int find(int node){
        if(parent[node]==node){
            return node;
        }
        parent[node]=find(parent[node]);
        return parent[node];
    }
    void union(int u,int v){
        int pu=find(u);
        int pv=find(v);
        if(pu==pv){
            return ;
        }
        if(rank[pu]<rank[pv]){
            parent[pu]=pv;
        }
        else if(rank[pu]>rank[pv]){
            parent[pv]=pu;
        }
         else if(rank[pu]==rank[pv]){
            parent[pu]=pv;
            rank[pv]++;
        }

    }
}