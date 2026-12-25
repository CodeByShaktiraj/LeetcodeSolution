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
    public ListNode swapPairs(ListNode head) {

        ListNode dummy = new ListNode(0);
        dummy.next = head;

        ListNode prev = dummy;

        while (prev.next != null && prev.next.next != null) {

            // Get the two nodes to swap
            ListNode first = prev.next;
            ListNode second = first.next;

            // Save the remaining list
            ListNode nextpair = second.next;

            // Swap the connections
            prev.next = second;
            second.next = first;
            first.next = nextpair;

            // Move prev to the next pair
            prev = first;
        }

        return dummy.next;
    }
}