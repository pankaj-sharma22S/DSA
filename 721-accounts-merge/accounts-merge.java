class Solution {
    public List<List<String>> accountsMerge(List<List<String>> accounts) {
        HashMap<String,Integer> map=new HashMap<>();
        int n=accounts.size();
        DisjointSet ds=new DisjointSet(n);
        for(int i=0; i<n; i++){
            for(int j=1; j<accounts.get(i).size(); j++){
                String word=accounts.get(i).get(j);
                if(!map.containsKey(word)){
                    map.put(word,i);
                }
                else{
                    ds.union(i,map.get(word));
                }
            }
        }
        List<TreeSet<String>> ans=new ArrayList<>();
        for (int i = 0; i < n; i++) {
            ans.add(new TreeSet<>());
            
        }
         for (String word : map.keySet()) {
        int k = ds.find(map.get(word));
        ans.get(k).add(word);
    }
        List<List<String>> result = new ArrayList<>();

    for (int i = 0; i < n; i++) {
      
        if (!ans.get(i).isEmpty()) {
        result.add(new ArrayList<>(ans.get(i)));
        result.get(result.size()-1).add(0,accounts.get(i).get(0));
    }
}
        return result;
    }
}


class DisjointSet {
    int[] parent;
    int[] rank;

    DisjointSet(int n) {
        parent = new int[n];
        rank = new int[n];

        for (int i = 0; i < n; i++) {
            parent[i] = i;
            rank[i] = 0;
        }
    }

    int find(int node) {
        if (parent[node] == node) {
            return node;
        }

        parent[node] = find(parent[node]);
        return parent[node];
    }

    void union(int u, int v) {
        int pu = find(u);
        int pv = find(v);

        if (pu == pv) {
            return;
        }

        if (rank[pu] < rank[pv]) {
            parent[pu] = pv;
        }
        else if (rank[pu] > rank[pv]) {
            parent[pv] = pu;
        }
        else {
            parent[pv] = pu;
            rank[pu]++;
        }
    }
}
