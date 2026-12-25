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
    public int pairSum(ListNode head) {
        ArrayList<Integer> nums=new ArrayList<>();
        ListNode temp=head;
        while(temp!=null){
            nums.add(temp.val);
            temp=temp.next;
        }
        int m=Integer.MIN_VALUE;
        for(int i=0;i<=nums.size()/2;i++){
            int sum=nums.get(i)+nums.get(nums.size()-1-i);
            m=Math.max(sum,m);
        } 
        return m;
    }
}