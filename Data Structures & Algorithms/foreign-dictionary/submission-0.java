

class Solution {
    public String foreignDictionary(String[] words) {
        Map<Character, Set<Character>> adj = new HashMap<>();
        Map<Character, Integer> inDegree = new HashMap<>();

        // Register all unique characters present in words
        for (String word : words) {
            for (int i = 0; i < word.length(); i++) {
                char ch = word.charAt(i);
                adj.putIfAbsent(ch, new HashSet<>());
                inDegree.putIfAbsent(ch, 0);
            }
        }

        // Compare adjacent words to derive ordering edges
        for (int i = 0; i < words.length - 1; i++) {
            String first = words[i];
            String second = words[i + 1];
            int minLen = Math.min(first.length(), second.length());
            boolean foundDiff = false;

            for (int j = 0; j < minLen; j++) {
                char c1 = first.charAt(j);
                char c2 = second.charAt(j);
                if (c1 != c2) {
                    // Add edge c1 -> c2 once
                    if (adj.get(c1).add(c2)) {
                        inDegree.put(c2, inDegree.get(c2) + 1);
                    }
                    foundDiff = true;
                    break;
                }
            }

            // Invalid order: e.g., "wrtkj" before "wrt"
            if (!foundDiff && first.length() > second.length()) {
                return "";
            }
        }

        Queue<Character> queue = new ArrayDeque<>();
        for (Map.Entry<Character, Integer> entry : inDegree.entrySet()) {
            if (entry.getValue() == 0) {
                queue.offer(entry.getKey());
            }
        }

        StringBuilder sb = new StringBuilder();
        while (!queue.isEmpty()) {
            char curr = queue.poll();
            sb.append(curr);

            for (char next : adj.get(curr)) {
                int updatedDeg = inDegree.get(next) - 1;
                inDegree.put(next, updatedDeg);
                if (updatedDeg == 0) {
                    queue.offer(next);
                }
            }
        }

        // Cycle exists if not all unique characters were emitted
        return sb.length() == inDegree.size() ? sb.toString() : "";
    }
}