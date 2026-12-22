/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    public boolean isPalindrome(ListNode head) {
        ArrayList<Integer> nums=new ArrayList<>();
        ListNode temp=head;
        while(temp!=null){
            nums.add(temp.val);
            temp=temp.next;
        }
        int i=0,j=nums.size()-1;
        while(i<j){
            if(nums.get(i)!=nums.get(j))return false;
            i++;
            j--;
        }
        return true;
    }
}