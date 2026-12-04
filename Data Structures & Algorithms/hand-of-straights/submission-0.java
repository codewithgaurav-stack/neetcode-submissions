

class Solution {
    public boolean isNStraightHand(int[] hand, int groupSize) {
        if (hand.length % groupSize != 0) {
            return false;
        }

        TreeMap<Integer, Integer> countMap = new TreeMap<>();
        for (int card : hand) {
            countMap.put(card, countMap.getOrDefault(card, 0) + 1);
        }

        while (!countMap.isEmpty()) {
            int start = countMap.firstKey();
            int startCount = countMap.get(start);

            for (int card = start; card < start + groupSize; card++) {
                int freq = countMap.getOrDefault(card, 0);
                if (freq < startCount) {
                    return false;
                }
                if (freq == startCount) {
                    countMap.remove(card);
                } else {
                    countMap.put(card, freq - startCount);
                }
            }
        }

        return true;
    }
}