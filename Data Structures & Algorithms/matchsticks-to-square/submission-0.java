class Solution {
    public boolean makesquare(int[] matchsticks) {
        if(matchsticks == null || matchsticks.length < 4) return false;

        int sum = 0;
        for(int stick : matchsticks){
            sum += stick;
        }

        if(sum % 4 != 0) return false;
        int target = sum / 4;

        Arrays.sort(matchsticks);
        if(matchsticks[matchsticks.length - 1] > target){
            return false;
        }

        int [] sides = new int[4];
        return backtrack(matchsticks, 0, sides, target);
    }

    private boolean backtrack(int [] sticks, int index, int [] sides, int target){
        if(index == sticks.length){
            return sides[0] == target && sides[1] == target && sides[2] == target && sides[3] == target;
        }

        int stick = sticks[index];
        Set<Integer> triedSideLengths = new HashSet<>();


        for(int i = 0; i < 4; i++){
            if(sides[i] + stick > target) continue;
            if(triedSideLengths.contains(sides[i])) continue;

            triedSideLengths.add(sides[i]);
            sides[i] += stick;

            if(backtrack(sticks, index + 1, sides, target)){
                return true;
            }

            sides[i] -= stick;
        }
    return false;
    }

    private void reverse(int [] arr){
        int l = 0;
        int r = arr.length - 1;
        while(l < r){
            int temp = arr[l];
            arr[l] = arr[r];
            arr[r] = temp;
            l++;
            r--;
        }
    }
}