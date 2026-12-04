

class Solution {
    private static class Edge {
        final String to;
        final double weight;

        Edge(String to, double weight) {
            this.to = to;
            this.weight = weight;
        }
    }

    public double[] calcEquation(List<List<String>> equations, double[] values, List<List<String>> queries) {
        Map<String, Map<String, Double>> graph = new HashMap<>();

        for (int i = 0; i < equations.size(); i++) {
            String a = equations.get(i).get(0);
            String b = equations.get(i).get(1);
            double val = values[i];

            graph.computeIfAbsent(a, k -> new HashMap<>()).put(b, val);
            graph.computeIfAbsent(b, k -> new HashMap<>()).put(a, 1.0 / val);
        }

        double[] ans = new double[queries.size()];
        for (int i = 0; i < queries.size(); i++) {
            String src = queries.get(i).get(0);
            String dst = queries.get(i).get(1);
            ans[i] = evaluate(graph, src, dst);
        }

        return ans;
    }

    private double evaluate(Map<String, Map<String, Double>> graph, String src, String dst) {
        if (!graph.containsKey(src) || !graph.containsKey(dst)) {
            return -1.0;
        }
        if (src.equals(dst)) {
            return 1.0;
        }

        Set<String> visited = new HashSet<>();
        Queue<Edge> queue = new ArrayDeque<>();

        visited.add(src);
        queue.offer(new Edge(src, 1.0));

        while (!queue.isEmpty()) {
            Edge curr = queue.poll();
            if (curr.to.equals(dst)) {
                return curr.weight;
            }

            Map<String, Double> neighbors = graph.get(curr.to);
            for (Map.Entry<String, Double> entry : neighbors.entrySet()) {
                String next = entry.getKey();
                if (!visited.contains(next)) {
                    visited.add(next);
                    queue.offer(new Edge(next, curr.weight * entry.getValue()));
                }
            }
        }

        return -1.0;
    }
}