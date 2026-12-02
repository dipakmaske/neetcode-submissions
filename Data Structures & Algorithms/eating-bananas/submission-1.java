class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int maxSpeed = piles[0];
        int min_hours = Integer.MAX_VALUE;
        for(int i:piles){
            maxSpeed=Math.max(maxSpeed,i);
        }
        int minSpeed = 1;
        // System.out.print(maxSpeed);
        while (minSpeed <= maxSpeed) {
            int speed = (minSpeed + maxSpeed) / 2;
            long hours = countHours(speed, piles);
            if (hours == h) {
                maxSpeed = speed - 1;
                min_hours = Math.min(speed, min_hours);
            } else if (hours > h) {
                minSpeed = speed + 1;
            } else {
                maxSpeed = speed - 1;
                min_hours = Math.min(speed, min_hours);
            }
            // System.out.println("minSpeed:"+minSpeed+"maxSpeed:"+maxSpeed);
        }
        return min_hours;
    }
    private long countHours(int speed, int[] piles) {
        long hours = 0;
        for (int i = 0; i < piles.length; i++) {
            if (piles[i] > speed && piles[i] % speed == 0) {
                hours = hours + (piles[i] / speed);
            } else if (piles[i] <= speed) {
                hours = hours + 1;
            } else if (piles[i] > speed) {
                hours = hours + (piles[i] / speed) + 1;
            }
        }
        return hours;
    }
}