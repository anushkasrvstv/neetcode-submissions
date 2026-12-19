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
    public ListNode mergeSorted(ListNode l1,ListNode l2){
        if(l1==null) return l2;
        if(l2==null) return l1;
        if(l1.val<l2.val){
            l1.next=mergeSorted(l1.next,l2);
            return l1;
        }
        else{
            l2.next=mergeSorted(l2.next,l1);
            return l2;
        }
    }
    public ListNode partition(int start,int end,ListNode[] lists){
        if(start==end) return lists[start];
        int mid=start+(end-start)/2;
        ListNode lx=partition(start,mid,lists);
        ListNode ly=partition(mid+1,end,lists);
        return mergeSorted(lx,ly);
    }
    public ListNode mergeKLists(ListNode[] lists) {
        int k=lists.length;
        if(k==0){
            return null;
        }
        return partition(0,k-1,lists);

    }
}
