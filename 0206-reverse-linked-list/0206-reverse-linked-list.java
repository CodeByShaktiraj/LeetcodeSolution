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
    public ListNode reverseList(ListNode head) {

        // Initialize three pointers
        ListNode prev = null;
        ListNode current = head;
        ListNode next = null;

        // Traverse the linked list
        while (current != null) {

            // Store the next node before changing the link
            next = current.next;

            // Reverse the current node's link
            current.next = prev;

            // Move prev one step forward
            prev = current;

            // Move current one step forward
            current = next;
        }

        // Prev becomes the new head
        return prev;
    }
}
