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
        ListNode dummy=new ListNode(-1);
        ListNode prev=dummy;
        ListNode curr=head;
        while(curr!=null){
            ArrayList<ListNode>list=new ArrayList<>();
           while(curr!=null && list.size()<k){
            list.add(curr);
            curr=curr.next;
        }
        if(list.size()<k){
         for(ListNode node:list){
            prev.next=node;
            prev=node;
         }
         break;
        }
        
        Collections.reverse(list);
        for(ListNode node:list){
            prev.next=node;
            prev=node;
         }
    }
    prev.next=null;
    return dummy.next;
        

        
    }
}