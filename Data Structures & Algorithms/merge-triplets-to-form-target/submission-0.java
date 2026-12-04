class Solution {
    public boolean mergeTriplets(int[][] triplets, int[] target) {
        int x = target[0];
        int y = target[1];
        int z = target[2];

        int maxA = 0;
        int maxB = 0;
        int maxC = 0;

        for (int[] t : triplets) {
            int a = t[0];
            int b = t[1];
            int c = t[2];

            // Skip triplets that would push any coordinate above target
            if (a > x || b > y || c > z) {
                continue;
            }

            maxA = Math.max(maxA, a);
            maxB = Math.max(maxB, b);
            maxC = Math.max(maxC, c);
        }

        return maxA == x && maxB == y && maxC == z;
    }
}