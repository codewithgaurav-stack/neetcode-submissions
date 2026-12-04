class Solution {
    public int candy(int[] ratings) {
        int n = ratings.length;
        if (n == 0) {
            return 0;
        }

        int totalCandies = 1;
        int up = 0;    // length of current strictly increasing streak
        int down = 0;  // length of current strictly decreasing streak
        int peak = 0;  // peak height reached on the most recent increasing streak

        for (int i = 1; i < n; i++) {
            if (ratings[i] > ratings[i - 1]) {
                up++;
                peak = up;
                down = 0;
                totalCandies += 1 + up;
            } else if (ratings[i] == ratings[i - 1]) {
                up = 0;
                down = 0;
                peak = 0;
                totalCandies += 1;
            } else { // ratings[i] < ratings[i - 1]
                up = 0;
                down++;
                totalCandies += down;
                // If the descending streak reaches or exceeds the peak height,
                // bump the peak child by 1 candy so it stays strictly higher.
                if (peak < down) {
                    totalCandies += 1;
                }
            }
        }

        return totalCandies;
    }
}