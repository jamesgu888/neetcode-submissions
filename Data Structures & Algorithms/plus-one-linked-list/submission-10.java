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
    public ListNode plusOne(ListNode head) {
        ListNode dummy = new ListNode(0, head);
        ListNode cur = dummy;
        ListNode prev = dummy;

        while (cur.next != null) {
            cur = cur.next;
            if (cur.val != 9) {
                prev = cur;
            }
        }

        if (prev == dummy) {
            prev.next = new ListNode(1, prev.next);
            prev = prev.next;
        } else {
            prev.val++;
        }
        prev = prev.next;

        while (prev != null) {
            prev.val = 0;
            prev = prev.next;
        }

        return dummy.next;
    }
}

/*



99


*/
