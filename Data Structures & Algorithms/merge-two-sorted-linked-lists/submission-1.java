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
    public ListNode mergeTwoLists(ListNode l1, ListNode l2) {
        ListNode newHead = new ListNode(-1);
        ListNode ptr = newHead;

        while(l1 != null || l2 != null){
            if(l1 == null){
                ptr.next = l2;
                break;
            }else if(l2 == null){
                ptr.next = l1;
                break;
            }else if(l1.val <= l2.val){
                ptr.next = l1;
                l1 = l1.next;
                ptr = ptr.next;
            }else{
                ptr.next = l2;
                l2 = l2.next;
                ptr = ptr.next;
            }
        }
    return newHead.next;
    }
}