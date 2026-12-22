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
    public ListNode reverseKGroup(ListNode head, int k) {
        ListNode temp=head;
        int count=0;
        while(temp!=null){
            count++;
            temp=temp.next;
        }
        temp=head;
        for(int j=0;j<count/k;j++){
            int[] arr=new int[k];
            ListNode t=temp;
            for(int i=0;i<k;i++){
                arr[i]=t.val;
                t=t.next;
            }
            t=temp;
            for(int i=0;i<k;i++){
                t.val=arr[k-1-i];
                t=t.next;
                temp=temp.next;
            }
        }
        return head;
    }
}