class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> group = new HashMap<>();
        for(int n : nums) {
            group.merge(n, 1, Integer::sum);
        }

        List<Integer>[] buckets = new List[nums.length + 1];
        for (Map.Entry<Integer, Integer> e : group.entrySet()) {
            int f = e.getValue();
            if (buckets[f] == null) buckets[f] = new ArrayList<>();
            buckets[f].add(e.getKey());
        }

        int[] res = new int[k];
        int idx = 0;
        for (int f = buckets.length - 1; f >= 0 && idx < k; f--) {
            if (buckets[f] == null) continue;
            for (int n : buckets[f]) {
                if (idx < k) res[idx++] = n;
            }
        }
        return res;
    }
}
