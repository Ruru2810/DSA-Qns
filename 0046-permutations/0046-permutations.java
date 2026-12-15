import java.util.*;
class Solution {
    public List<List<Integer>> permute(int[] nums) {
        List<Integer> temp = new ArrayList<>();
        Set<Integer> sb = new HashSet<>();
        List<List<Integer>> ans = new ArrayList<>();
        solve(nums, temp, sb, ans);
        return ans;
    }
    public void solve(int[] nums, List<Integer> temp,
        Set<Integer> sb, List<List<Integer>> ans) {
        if (temp.size() == nums.length) {
            ans.add(new ArrayList<>(temp));
            return;
        }
        for (int i = 0; i < nums.length; i++) {
            if (sb.contains(i) == false) {
                temp.add(nums[i]);
                sb.add(i);
                solve(nums, temp, sb, ans);
                sb.remove(i);
                temp.remove(temp.size() - 1);
            }
        }
    }
}