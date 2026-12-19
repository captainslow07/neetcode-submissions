class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int minEatingSpeed = 1;

        long maxTime = getTimeToEat(piles, 1);

        if (maxTime <= h) {
            return minEatingSpeed;
        }

        int maxEatingSpeed = Arrays.stream(piles).max().getAsInt();

        return searchRecurse(
            piles,
            h,
            minEatingSpeed,
            maxEatingSpeed
        );
    }

    public int searchRecurse(
        int[] piles,
        int targetTime,
        int minEatingSpeed,
        int maxEatingSpeed
    ) {
        if (minEatingSpeed > maxEatingSpeed) {
            return minEatingSpeed;
        }

        // Overflow-safe midpoint
        int mid = minEatingSpeed +
                  (maxEatingSpeed - minEatingSpeed) / 2;

        long timeToEat = getTimeToEat(piles, mid);

        if (timeToEat > targetTime) {
            // Need to eat faster
            return searchRecurse(
                piles,
                targetTime,
                mid + 1,
                maxEatingSpeed
            );
        }

        // Can potentially eat slower
        return searchRecurse(
            piles,
            targetTime,
            minEatingSpeed,
            mid - 1
        );
    }

    public long getTimeToEat(int[] piles, int rate) {
        return Arrays.stream(piles)
                     .mapToLong(pile ->
                         ((long) pile + rate - 1) / rate
                     )
                     .sum();
    }
}