import java.util.*;

class Solution {
    public boolean containsNearbyDuplicate(int[] nums, int k) {

        HashMap<Integer, Integer> hm = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {

            if (hm.containsKey(nums[i])) {

                int previousIndex = hm.get(nums[i]);

                if (i - previousIndex <= k) {
                    return true;
                }
            }

            hm.put(nums[i], i);
        }

        return false;
    }
}
