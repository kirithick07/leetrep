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
        for(int i=0;i<k;i++){
        if(temp==null){
            return head;
        }
            temp=temp.next;
        }
        ListNode prev=reverseKGroup(temp,k);
        ListNode curr=head;

        for(int i=0;i<k;i++){
           ListNode t=curr.next;
            curr.next=prev;
            prev=curr;
            curr=t;
        }       
        return prev;
    }
}