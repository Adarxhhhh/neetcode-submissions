class Solution {
    public int mySqrt(int x) {
        if(x == 0) return 0;
        if(x < 4) return 1;
        long l = 1;
        long r = x/2;

        long sqrt = 0;

        while(l <= r){
            long mid = l + (r - l)/2;
            long sqr = mid * mid;

            if(sqr <= x){
                sqrt = mid;
                l = mid + 1;
            }else{
                r = mid - 1;
            }
        }

    return (int)sqrt;
    }
}