import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> ll = new ArrayList<>();

        for (int i = 0; i < nums.length - 2; i++) {

            // Bug 2 fix: skip duplicate values for the first element
            if (i > 0 && nums[i] == nums[i - 1]) continue;

            int l = i + 1;
            int r = nums.length - 1;

            while (l < r) {
                int sum = nums[i] + nums[l] + nums[r];

                if (sum == 0) {
                    ll.add(Arrays.asList(nums[i], nums[l], nums[r]));
                    l++;
                    r--;

                    // Bug 3 fix: skip duplicate values for second and third elements
                    while (l < r && nums[l] == nums[l - 1]) l++;
                    while (l < r && nums[r] == nums[r + 1]) r--;
                } else if (sum < 0) {
                    // Bug 1 fix: sum too small, move left pointer right
                    l++;
                } else {
                    // Bug 1 fix: sum too large, move right pointer left
                    r--;
                }
            }
        }

        return ll;
    }
}