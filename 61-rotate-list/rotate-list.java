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
    public ListNode rotateRight(ListNode head, int k) {
        if(head==null || head.next==null)return head;
        ListNode temp = head;
        int n=0;
        while(temp!=null){
            temp=temp.next;
            n++;
        }
        k=k%n;
        if (k == 0) {
            return head;
        }
        temp = head;
        int prev=temp.val;
        for (int i = 0; i < k; i++) {
            temp = head;
            prev=temp.val;
            while (temp != null) {
                int t=temp.val;
                temp.val=prev;
                prev=t;
                temp=temp.next;
            }
            head.val = prev;
        }
        return head;
    }
}