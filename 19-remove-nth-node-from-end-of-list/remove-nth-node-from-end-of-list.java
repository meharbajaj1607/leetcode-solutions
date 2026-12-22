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
    public ListNode removeNthFromEnd(ListNode head, int n) {
        if (head == null || head.next == null) {
            head = null;
            return head;
        }
        int count = 0;
        ListNode temp = head;
        while (temp != null) {
            temp = temp.next;
            count++;
        }
        if (count == n) {
            return head.next;
        }
        temp = head;
        int i = (count - n - 1);
        System.out.print(i);
        for (int k = 0; k < i; k++) {
            temp = temp.next;
        }
        temp.next = temp.next.next;
        return head;
    }
}