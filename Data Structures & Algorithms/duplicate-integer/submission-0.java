class Solution {
    public boolean hasDuplicate(int[] nums) {
        Set<Integer> newArr = new HashSet<>();
        for (int num : nums) {
            if(!newArr.add(num)) {
                return true;
            }
        }
        return false;
    }
}