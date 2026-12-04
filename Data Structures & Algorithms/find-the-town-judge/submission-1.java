class Solution {
    public int findJudge(int n, int[][] trust) {
        if (n == 1 && trust.length == 0) {
            return 1;
        }

        int[] trustScore = new int[n + 1];
        for (int[] edge : trust) {
            int truster = edge[0];
            int trusted = edge[1];
            trustScore[truster]--;
            trustScore[trusted]++;
        }

        for (int person = 1; person <= n; person++) {
            if (trustScore[person] == n - 1) {
                return person;
            }
        }

        return -1;
    }
}