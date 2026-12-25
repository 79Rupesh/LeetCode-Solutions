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
        // Two dummy heads to simplify appending nodes
        ListNode beforeHead = new ListNode(0);
        ListNode afterHead = new ListNode(0);
        
        // Tail pointers for the two lists
        ListNode before = beforeHead;
        ListNode after = afterHead;
        
        ListNode curr = head;
        while (curr != null) {
            if (curr.val < x) {
                before.next = curr;
                before = before.next;
            } else {
                after.next = curr;
                after = after.next;
            }
            curr = curr.next;
        }
        
        // Terminate the 'after' list to avoid cycles
        after.next = null;
        
        // Connect the two partitions
        before.next = afterHead.next;
        
        return beforeHead.next;
    }
}
