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
    public ListNode sortList(ListNode head) {
        if (head == null || head.next == null) return head;

        // Count nodes to determine the number of passes.
        int n = 0;
        for (ListNode node = head; node != null; node = node.next) {
            n++;
        }

        ListNode dummy = new ListNode(0);
        dummy.next = head;

        // Merge runs of size 1, 2, 4, and so on.
        for (int size = 1; size < n; size *= 2) {
            ListNode current = dummy.next;
            ListNode tail = dummy;

            while (current != null) {
                // Detach two runs and retain the remaining list.
                ListNode left = current;
                ListNode right = split(left, size);
                current = split(right, size);

                // Merge the runs onto the sorted portion.
                while (left != null && right != null) {
                    if (left.val <= right.val) {
                        tail.next = left;
                        left = left.next;
                    } else {
                        tail.next = right;
                        right = right.next;
                    }
                    tail = tail.next;
                }

                // Attach any nodes left in either run.
                tail.next = (left != null) ? left : right;
                while (tail.next != null) {
                    tail = tail.next;
                }
            }
        }

        return dummy.next;
    }

    // Cut after at most size nodes and return the next run.
    private ListNode split(ListNode head, int size) {
        if (head == null) return null;

        for (int i = 1; i < size && head.next != null; i++) {
            head = head.next;
        }

        ListNode next = head.next;
        head.next = null;
        return next;
    }
}
