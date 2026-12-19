class Solution {
    public int findDuplicate(int[] nums) {
        int slow=nums[0], fast=nums[0];
        // Use slow-fast pointer to find intersection point inside cycle
        do {
            slow=nums[slow];
            fast=nums[nums[fast]];
        } while(slow!=fast);
        System.out.println(slow+ " " + fast);
        // Find Starting point of cycle
        int head=nums[0];
        while (head!=slow) {
            head=nums[head];
            slow=nums[slow];
        }
        return head;
    }
}
