class Solution {
    public int[] twoSum(int[] nums, int target) {
    //     int s = 0;
    //     int l = nums.length - 1;
    //     int[] r = new int[2];
    //     while (s < l) {
    //         if (nums[s] + nums[l] == target) {
    //             r[0] = s;
    //             r[1] = l;
    //             break;

    //         } else if (nums[s] + nums[l] > target) {
    //             l--;
    //         }

    //         else if (nums[s] + nums[l] < target) {
    //             s++;
    //         }
    //     }
    //   //  return r;

      Map<Integer, Integer> indices = new HashMap<>();  // val -> index

        for (int i = 0; i < nums.length; i++) {
            indices.put(nums[i], i);
        }

        for (int i = 0; i < nums.length; i++) {
            int diff = target - nums[i];
            if (indices.containsKey(diff) && indices.get(diff) != i) {
                return new int[]{i, indices.get(diff)};
            }
        }

        return new int[0];
    }
}
