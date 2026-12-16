class Solution {
    List<List<Integer>> res = new ArrayList<>();

    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        solve(candidates, target, 0, new ArrayList<>());
        return res;
    }

    void solve(int[] nums, int target, int start, List<Integer> cur) {
        if (target == 0) {
            res.add(new ArrayList<>(cur));
            return;
        }
        if (target < 0) return;
        for (int i = start; i < nums.length; i++) {
            cur.add(nums[i]);
            solve(nums, target - nums[i], i, cur);
            cur.remove(cur.size() - 1);
        }
    }
}