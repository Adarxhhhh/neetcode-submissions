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
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        ListNode head = new ListNode(-1);
        ListNode ptr = head;
        int carry = 0;
        while(l1 != null || l2 != null){
            int sum = carry;

            if(l1 == null){
                sum += l2.val;
                l2 = l2.next;
            }else if(l2 == null){
                sum += l1.val;
                l1 = l1.next;
            }else{
                sum += l1.val + l2.val;
                l1 = l1.next;
                l2 = l2.next;
            }

            ListNode newNode = new ListNode(sum % 10);
            carry = sum / 10;
            ptr.next = newNode;
            ptr = ptr.next;
        }

        if(carry > 0){
            ListNode newNode = new ListNode(carry);
            ptr.next = newNode;
        }

    return head.next;
    }
}
