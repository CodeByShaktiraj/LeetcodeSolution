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

        // If list is empty or k is 1, no reversal is needed
        if (head == null || k == 1) {
            return head;
        }

        // Dummy node helps manage the head of the list
        ListNode dummy = new ListNode(0, head);

        // Points to the node before the current group
        ListNode prevGroup = dummy;

        while (true) {

            // Step 1: Find the kth node of the current group
            ListNode kth = prevGroup;

            for (int i = 0; i < k && kth != null; i++) {
                kth = kth.next;
            }

            // If fewer than k nodes remain, stop
            if (kth == null) {
                break;
            }

            // Step 2: Save the first node of the next group
            ListNode groupNext = kth.next;

            // Step 3: Reverse the current group
            ListNode prev = groupNext;
            ListNode current = prevGroup.next;

            while (current != groupNext) {

                ListNode next = current.next;

                current.next = prev;
                prev = current;
                current = next;
            }

            // Step 4: Connect the reversed group
            ListNode oldGroupStart = prevGroup.next;

            prevGroup.next = kth;

            // Step 5: Move to the next group
            prevGroup = oldGroupStart;
        }

        return dummy.next;
    }
}