class Solution {
    public int removeStones(int[][] stones) {
       int n=stones.length;
      
       DisjointSet ds=new DisjointSet(n);
       for(int i=0; i<n; i++){
        for(int j=1; j<n; j++){
            if(stones[i][0]==stones[j][0]||
            stones[i][1]==stones[j][1]
            ){
                    ds.union(i,j);
            }
        }
       } 

        int components = 0;

        for(int i = 0; i < n; i++) {
            if(ds.find(i) == i) {
                components++;
            }
        }
return n-components;
    }
}

class DisjointSet {
    int[] parent;
    int[] rank;

    DisjointSet(int n) {
        parent = new int[n];
        rank = new int[n];

        for(int i = 0; i < n; i++) {
            parent[i] = i;
            rank[i] = 0;
        }
    }

    int find(int node) {
        if(parent[node] == node) {
            return node;
        }

        parent[node] = find(parent[node]);
        return parent[node];
    }

    void union(int u, int v) {
        int pu = find(u);
        int pv = find(v);

        if(pu == pv) return;

        if(rank[pu] < rank[pv]) {
            parent[pu] = pv;
        }
        else if(rank[pu] > rank[pv]) {
            parent[pv] = pu;
        }
        else {
            parent[pv] = pu;
            rank[pu]++;
        }
    }
}