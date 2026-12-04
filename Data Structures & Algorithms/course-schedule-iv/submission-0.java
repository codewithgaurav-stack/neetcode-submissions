

class Solution {
    public List<Boolean> checkIfPrerequisite(int numCourses, int[][] prerequisites, int[][] queries) {
        List<List<Integer>> adj = new ArrayList<>(numCourses);
        for (int i = 0; i < numCourses; i++) {
            adj.add(new ArrayList<>());
        }

        int[] inDegree = new int[numCourses];
        boolean[][] isPrereq = new boolean[numCourses][numCourses];

        for (int[] edge : prerequisites) {
            int prereq = edge[0];
            int course = edge[1];
            adj.get(prereq).add(course);
            inDegree[course]++;
            isPrereq[prereq][course] = true;
        }

        Queue<Integer> queue = new ArrayDeque<>();
        for (int i = 0; i < numCourses; i++) {
            if (inDegree[i] == 0) {
                queue.offer(i);
            }
        }

        while (!queue.isEmpty()) {
            int curr = queue.poll();

            for (int nextCourse : adj.get(curr)) {
                for (int prev = 0; prev < numCourses; prev++) {
                    if (isPrereq[prev][curr]) {
                        isPrereq[prev][nextCourse] = true;
                    }
                }

                inDegree[nextCourse]--;
                if (inDegree[nextCourse] == 0) {
                    queue.offer(nextCourse);
                }
            }
        }

        List<Boolean> answer = new ArrayList<>(queries.length);
        for (int[] q : queries) {
            answer.add(isPrereq[q[0]][q[1]]);
        }

        return answer;
    }
}