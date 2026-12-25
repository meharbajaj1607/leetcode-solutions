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
    public ListNode deleteMiddle(ListNode head) {
        if(head==null || head.next==null)return null;
        int count=0;
        ListNode slow=head,fast=head,prev=head;
        while(prev!=null){
            prev=prev.next;
            count++;
        }
        while(fast.next!=null && fast.next.next!=null){
            prev=slow;
            slow=slow.next;
            fast=fast.next.next;
            //System.out.println(prev.val+" "+slow.val+" "+fast.val);
        }
        System.out.println(count);
        if(count%2==0){
            prev=slow;
            slow=slow.next;
        }
        prev.next=slow.next;
        return head;
    }
}