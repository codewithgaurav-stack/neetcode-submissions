

class Solution {
    public int ladderLength(String beginWord, String endWord, List<String> wordList) {
        Set<String> wordSet = new HashSet<>(wordList);
        if (!wordSet.contains(endWord)) {
            return 0;
        }

        int wordLen = beginWord.length();
        // Map wildcard patterns like "h*t" -> ["hot", "hit"]
        Map<String, List<String>> patternMap = new HashMap<>();
        wordSet.add(beginWord);

        for (String word : wordSet) {
            char[] chars = word.toCharArray();
            for (int i = 0; i < wordLen; i++) {
                char orig = chars[i];
                chars[i] = '*';
                String pattern = new String(chars);
                patternMap.computeIfAbsent(pattern, k -> new ArrayList<>()).add(word);
                chars[i] = orig;
            }
        }

        Queue<String> queue = new ArrayDeque<>();
        Set<String> visited = new HashSet<>();
        queue.offer(beginWord);
        visited.add(beginWord);

        int steps = 1;

        while (!queue.isEmpty()) {
            int levelSize = queue.size();

            for (int i = 0; i < levelSize; i++) {
                String curr = queue.poll();
                if (curr.equals(endWord)) {
                    return steps;
                }

                char[] chars = curr.toCharArray();
                for (int pos = 0; pos < wordLen; pos++) {
                    char orig = chars[pos];
                    chars[pos] = '*';
                    String pattern = new String(chars);
                    chars[pos] = orig;

                    List<String> neighbors = patternMap.get(pattern);
                    if (neighbors != null) {
                        for (String next : neighbors) {
                            if (!visited.contains(next)) {
                                visited.add(next);
                                queue.offer(next);
                            }
                        }
                    }
                }
            }

            steps++;
        }

        return 0;
    }
}