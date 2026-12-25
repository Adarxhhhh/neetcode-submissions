class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> freq = new HashMap<>();
        int maxFreq = 0;

        for(int num : nums){
            freq.put(num, freq.getOrDefault(num, 0) + 1);
            maxFreq = Math.max(maxFreq, freq.get(num));
        }

        List<List<Integer>> buckets = new ArrayList<>();
        for(int i = 0; i <= maxFreq; i++){
            buckets.add(new ArrayList<>());
        }

        for(Map.Entry<Integer, Integer> entry : freq.entrySet()){
            int key = entry.getKey();
            int value = entry.getValue();

            buckets.get(value).add(key);
        }

        int [] res = new int[k];
        int idx = k - 1;

        for(int i = maxFreq; i >= 0 && idx >= 0 ; i--){
            List<Integer> curr = buckets.get(i);

            for(int j = 0; j < curr.size() && idx >= 0; j++){
                res[idx--] = curr.get(j);
            }
        }

    return res;
    }
}
