class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> group = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            if(!group.isEmpty() && group.containsKey(nums[i])) {
                group.put(nums[i], group.get(nums[i]) + 1);
            } else {
                group.put(nums[i], 1);
            }
        }
        
        return group.entrySet().stream()
            .sorted(Map.Entry.<Integer, Integer>comparingByValue().reversed())
            .limit(k)
            .mapToInt(Map.Entry::getKey)
            .toArray();
    }
}
