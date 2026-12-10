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
    public ListNode partition(ListNode head, int x) {
        ListNode dummyBefore = new ListNode(0);
        ListNode tailBefore = dummyBefore;
        ListNode dummyAfter = new ListNode(0);
        ListNode tailAfter = dummyAfter;

        ListNode cur = head;
        while (cur != null) {
            if (cur.val < x) {
                tailBefore.next = cur;
                tailBefore = tailBefore.next;
            } else {
                tailAfter.next = cur;
                tailAfter = tailAfter.next;
            }
            
            cur = cur.next;
        }

        tailAfter.next = null;
        tailBefore.next = dummyAfter.next;
        return dummyBefore.next;
    }
}
