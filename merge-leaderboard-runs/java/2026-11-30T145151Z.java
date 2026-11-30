/**
 * Definition for singly-linked list.
 * class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    public ListNode mergeRuns(ListNode runA, ListNode runB) {
        if (runA == null) return runB;
        if (runB == null) return runA;
        
        ListNode head;

        if (runA.val < runB.val) {
            head = runA;
            runA = runA.next;
        } else {
            head = runB;
            runB = runB.next;
        }

        ListNode curr = head;

        while (runA != null && runB != null) {
            if (runA.val < runB.val) {
                curr.next = runA;
                runA = runA.next;
            } else {
                curr.next = runB;
                runB = runB.next;
            }
            curr = curr.next;
        }

        if (runA != null) {
            curr.next = runA;
        }

        if (runB != null) {
            curr.next = runB;
        }
        
        return head;
    }
}
