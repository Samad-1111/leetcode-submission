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

        ListNode dummy = new ListNode(0);
        dummy.next = head;

        ListNode prev = dummy;

        while (true) {

            ListNode curr = prev;

            for (int i = 0; i < k && curr != null; i++) {
                curr = curr.next;
            }

            if (curr == null) {
                break;
            }

            ListNode next = curr.next;

            ListNode first = prev.next;
            ListNode before = next;

            curr = first;

            while (curr != next) {
                ListNode temp = curr.next;
                curr.next = before;
                before = curr;
                curr = temp;
            }

            prev.next = before;
            prev = first;
        }

        return dummy.next;
    }
}
