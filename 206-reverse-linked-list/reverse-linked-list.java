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
    public ListNode reverseList(ListNode head) {
        // ListNode prev = null;
        // ListNode curr = head;
        // while(curr!=null){
        //     ListNode temp = curr.next;
        //     curr.next = prev;
        //     prev = curr;
        //     curr = temp;
        // }
        // return prev;
        if(head==null)return null;
        if(head.next==null)return head;
        ListNode temp=head;
        ArrayList<Integer>nums=new ArrayList<>();
        while(temp!=null){
            nums.add(temp.val);
            temp=temp.next;
        }
        temp=head;
        for(int i=0;i<nums.size();i++){
            temp.val=nums.get(nums.size()-i-1);
            temp=temp.next;
        }
        return head;
    }
}