

class Solution {
    private static class DSU {
        private final int[] parent;
        private final int[] rank;
        private int components;

        DSU(int n) {
            this.parent = new int[n];
            this.rank = new int[n];
            this.components = n;
            for (int i = 0; i < n; i++) {
                parent[i] = i;
            }
        }

        int find(int x) {
            while (parent[x] != x) {
                parent[x] = parent[parent[x]];
                x = parent[x];
            }
            return x;
        }

        boolean union(int a, int b) {
            int rootA = find(a);
            int rootB = find(b);
            if (rootA == rootB) {
                return false;
            }
            if (rank[rootA] < rank[rootB]) {
                parent[rootA] = rootB;
            } else if (rank[rootA] > rank[rootB]) {
                parent[rootB] = rootA;
            } else {
                parent[rootB] = rootA;
                rank[rootA]++;
            }
            components--;
            return true;
        }
    }

    public List<List<Integer>> findCriticalAndPseudoCriticalEdges(int n, int[][] edges) {
        int m = edges.length;
        // Each entry: {u, v, weight, originalIndex}
        int[][] indexedEdges = new int[m][4];
        for (int i = 0; i < m; i++) {
            indexedEdges[i][0] = edges[i][0];
            indexedEdges[i][1] = edges[i][1];
            indexedEdges[i][2] = edges[i][2];
            indexedEdges[i][3] = i;
        }

        Arrays.sort(indexedEdges, Comparator.comparingInt(a -> a[2]));

        int baseWeight = buildMstWeight(n, indexedEdges, -1, -1);

        List<Integer> critical = new ArrayList<>();
        List<Integer> pseudoCritical = new ArrayList<>();

        for (int i = 0; i < m; i++) {
            int origIdx = indexedEdges[i][3];

            // 1. Check if excluding this edge increases weight or disconnects graph
            int excludedWeight = buildMstWeight(n, indexedEdges, origIdx, -1);
            if (excludedWeight > baseWeight) {
                critical.add(origIdx);
                continue;
            }

            // 2. Otherwise, check if forcing this edge still achieves baseWeight
            int includedWeight = buildMstWeight(n, indexedEdges, -1, origIdx);
            if (includedWeight == baseWeight) {
                pseudoCritical.add(origIdx);
            }
        }

        List<List<Integer>> result = new ArrayList<>(2);
        result.add(critical);
        result.add(pseudoCritical);
        return result;
    }

    private int buildMstWeight(int n, int[][] sortedEdges, int skipOrigIdx, int forceOrigIdx) {
        DSU dsu = new DSU(n);
        int weight = 0;

        if (forceOrigIdx != -1) {
            for (int[] edge : sortedEdges) {
                if (edge[3] == forceOrigIdx) {
                    dsu.union(edge[0], edge[1]);
                    weight += edge[2];
                    break;
                }
            }
        }

        for (int[] edge : sortedEdges) {
            int origIdx = edge[3];
            if (origIdx == skipOrigIdx || origIdx == forceOrigIdx) {
                continue;
            }
            if (dsu.union(edge[0], edge[1])) {
                weight += edge[2];
                if (dsu.components == 1) {
                    break;
                }
            }
        }

        return dsu.components == 1 ? weight : Integer.MAX_VALUE;
    }
}