class Solution {
    public boolean validTree(int n, int[][] edges) {
        if (n <= 0) {
            return false;
        }
        // A tree with n nodes must have exactly n - 1 edges
        if (edges.length != n - 1) {
            return false;
        }

        int[] parent = new int[n];
        int[] rank = new int[n];
        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }

        for (int[] edge : edges) {
            int rootA = find(parent, edge[0]);
            int rootB = find(parent, edge[1]);

            // Both endpoints already share a root -> cycle detected
            if (rootA == rootB) {
                return false;
            }

            union(parent, rank, rootA, rootB);
        }

        return true;
    }

    private int find(int[] parent, int x) {
        while (parent[x] != x) {
            parent[x] = parent[parent[x]]; // Path halving / compression
            x = parent[x];
        }
        return x;
    }

    private void union(int[] parent, int[] rank, int rootA, int rootB) {
        if (rank[rootA] < rank[rootB]) {
            parent[rootA] = rootB;
        } else if (rank[rootA] > rank[rootB]) {
            parent[rootB] = rootA;
        } else {
            parent[rootB] = rootA;
            rank[rootA]++;
        }
    }
}