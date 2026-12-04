
class Solution {
    public int openLock(String[] deadends, String target) {
        Set<String> blocked = new HashSet<>();
        for (String d : deadends) {
            blocked.add(d);
        }

        String start = "0000";
        if (blocked.contains(start)) {
            return -1;
        }
        if (start.equals(target)) {
            return 0;
        }

        Queue<String> queue = new ArrayDeque<>();
        queue.offer(start);
        blocked.add(start); // Mark visited to prevent revisiting

        int turns = 0;

        while (!queue.isEmpty()) {
            int levelSize = queue.size();
            turns++;

            for (int i = 0; i < levelSize; i++) {
                String curr = queue.poll();
                char[] chars = curr.toCharArray();

                for (int wheel = 0; wheel < 4; wheel++) {
                    char original = chars[wheel];

                    for (int delta : new int[]{-1, 1}) {
                        char nextChar = (char) (((original - '0' + delta + 10) % 10) + '0');
                        chars[wheel] = nextChar;
                        String next = new String(chars);

                        if (next.equals(target)) {
                            return turns;
                        }

                        if (!blocked.contains(next)) {
                            blocked.add(next);
                            queue.offer(next);
                        }
                    }

                    chars[wheel] = original;
                }
            }
        }

        return -1;
    }
}