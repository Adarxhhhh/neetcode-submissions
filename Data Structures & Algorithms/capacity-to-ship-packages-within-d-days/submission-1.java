class Solution {
    public int shipWithinDays(int[] weights, int days) {
        int min = 0;
        int max = 0;

        for(int weight : weights){
            min = Math.max(min, weight);
            max += weight;
        }

        while(min <= max){
            int currCapacity = min + (max - min)/2;
            int currDays = 0;
            int cap = 0;
            for(int weight : weights){
                int added = cap + weight;
                if(added < currCapacity){
                    cap += weight;
                }else if(added == currCapacity){
                    cap = 0;
                    currDays++;
                }else if(added >= currCapacity){
                    cap = weight;
                    currDays++;
                }
            }

            if(cap > 0){
                currDays++;
            }

            if(currDays <= days){
                max = currCapacity - 1;
            }else{
                min = currCapacity + 1;
            }
        }

    return min;
    }
}