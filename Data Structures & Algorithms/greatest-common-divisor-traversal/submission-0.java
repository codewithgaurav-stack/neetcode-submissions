class Solution {
    public boolean canTraverseAllPairs(int[] nums) {
        int n = nums.length;
        if (n == 1) return true;

        int maxVal = 0;
        for (int num : nums) {
            if (num == 1) return false; // 1 cannot connect to anything if n > 1
            if (num > maxVal) maxVal = num;
        }

        // 1. Precompute Smallest Prime Factor (SPF) up to maxVal
        int[] spf = new int[maxVal + 1];
        for (int i = 2; i <= maxVal; i++) {
            if (spf[i] == 0) {
                for (int j = i; j <= maxVal; j += i) {
                    if (spf[j] == 0) {
                        spf[j] = i;
                    }
                }
            }
        }

        // 2. Initialize DSU (nodes 0..n-1 are indices, nodes n..n+maxVal are prime factors)
        DSU dsu = new DSU(n + maxVal + 1);

        // 3. Union each index with all of its prime factors
        for (int i = 0; i < n; i++) {
            int x = nums[i];
            while (x > 1) {
                int prime = spf[x];
                dsu.union(i, n + prime);
                while (x % prime == 0) {
                    x /= prime;
                }
            }
        }

        // 4. Verify all indices belong to the same connected component
        int root = dsu.find(0);
        for (int i = 1; i < n; i++) {
            if (dsu.find(i) != root) {
                return false;
            }
        }

        return true;
    }

    // Fast array-based Disjoint Set Union with Path Compression & Union by Size
    private static class DSU {
        int[] parent;
        int[] size;

        DSU(int n) {
            parent = new int[n];
            size = new int[n];
            for (int i = 0; i < n; i++) {
                parent[i] = i;
                size[i] = 1;
            }
        }

        int find(int x) {
            if (parent[x] != x) {
                parent[x] = find(parent[x]);
            }
            return parent[x];
        }

        void union(int x, int y) {
            int rootX = find(x);
            int rootY = find(y);
            if (rootX != rootY) {
                if (size[rootX] < size[rootY]) {
                    parent[rootX] = rootY;
                    size[rootY] += size[rootX];
                } else {
                    parent[rootY] = rootX;
                    size[rootX] += size[rootY];
                }
            }
        }
    }
}
