class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        long l = 1;
        long r = 0;

        for(int pile : piles){
            r = Math.max(r, pile);
        }

        while(l <= r){
            long currSpeed = l + (r - l)/2;
            long currTime = 0;

            for(int pile : piles){
                currTime += (pile + currSpeed - 1) / currSpeed;
            }

            if(currTime <= h){
                r = currSpeed - 1;
            }else{
                l = currSpeed + 1;
            }
        }
    return (int)l;
    }
}
