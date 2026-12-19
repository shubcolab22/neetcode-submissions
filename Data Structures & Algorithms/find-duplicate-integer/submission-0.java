class Solution {
    public int findDuplicate(int[] nums) {
        int slow = 0;
        int fast = 0;
//1. Start slow and fast at index 0.
// 2. Move slow one link and fast two links until they meet inside the cycle
        while (true) {
            slow = nums[slow];
            fast = nums[nums[fast]];
            if (slow == fast) {
                break;
            }
        }
//3. Reset slow to index 0. Keep fast where they met.
//4. Move both one link at a time until they meet again:
     slow = 0;
        while (true) {
            slow = nums[slow];
            fast = nums[fast];
            if (slow == fast) {
                return slow;
            }
        }
      //  Return their meeting value. It is the duplicate.
    }
}
