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
    public ListNode insertionSortList(ListNode head) {
       if (head == null || head.next == null) {
            return head;
        }
        // Dummy node to maintain the beginning of the sorted list
        ListNode dummy = new ListNode(0);

        // Pointer to traverse the original linked list
        ListNode current = head;

        while (current != null) {

            // Save the next node before changing current.next
            ListNode next = current.next;

            // Start searching from the beginning of the sorted list
            ListNode prev = dummy;

            // Find the correct position for the current node
            while (prev.next != null && prev.next.val <= current.val) {
                prev = prev.next;
            }

            // Insert current node into its correct sorted position
            current.next = prev.next;
            prev.next = current;

            // Move to the next node in the original list
            current = next;
        }

        // Return the sorted list, skipping the dummy node
        return dummy.next;
    }
}


/*for(i=1; i<n; i++){
	temp = a[i]
	j = i-1
	while(j>= 0 && a[j] > temp)
	{
		a[j+1] =a[j]
		j--
	}
	a[j+1] = temp;
}


 */