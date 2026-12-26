class Solution {
    private Map<String, Integer> memo = new HashMap<>();

    public int findTargetSumWays(int[] nums, int target) {
        memo.clear();
        return f(0, target, nums);
    }

    private int f(int i, int target, int[] nums) {

        if (i == nums.length) {
            return target == 0 ? 1 : 0;
        }

        String key = i + "-" + target;

        if (memo.containsKey(key)) {
            return memo.get(key);
        }

        int add = f(i + 1, target - nums[i], nums);
        int subtract = f(i + 1, target + nums[i], nums);

        memo.put(key, add + subtract);

        return add + subtract;
    }
}