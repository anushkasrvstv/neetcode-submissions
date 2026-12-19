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
        if(head==null || k==1) return head;
        ListNode dummy=new ListNode(0);
        ListNode groupPrev=dummy;
        dummy.next=head;
        
        while(true){
            ListNode kth=groupPrev;
        for(int i=0;i<k && kth!=null ;i++){
          kth=kth.next;
        } 
        if(kth==null) break; 
        ListNode groupNext=kth.next;      
        ListNode prev=groupNext;
        ListNode current=groupPrev.next;
        while(current!=groupNext){
            ListNode next=current.next;
            current.next=prev;
            prev=current;
            current=next;
        }
        ListNode old=groupPrev.next;
        groupPrev.next=kth;
        groupPrev=old;
    }
    return dummy.next;
    }
}
