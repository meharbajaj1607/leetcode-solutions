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
    public void reorderList(ListNode head){
        ArrayList<Integer> nums=new ArrayList<>();
        ListNode temp=head;
        while(temp!=null){
            nums.add(temp.val);
            temp=temp.next;
        }
        ListNode t1=head;
        int i=0,n=nums.size(),left=0,right=n-1;
        while(t1!=null){
            if(i%2==0){
                t1.val=nums.get(left);
                left++;
            }else {
                t1.val=nums.get(right);
                right--;
            }
            i++;
            t1=t1.next;
        }
    }
}