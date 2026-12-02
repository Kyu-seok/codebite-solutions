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
 
 /*
    head = [10,20,30,40,50,60], n = 3
    size = 6
    i = 6 - 3 = 3

 */
class Solution {
    public ListNode dropTailBooking(ListNode head, int n) {
        ListNode curr = head;
        
        int size = 0;
        
        while (curr != null) {
            size++;
            curr = curr.next;
        }
        
        curr = head;
        
        int i = size - n;
        
        if (i == 0) return head.next;
        
        while (i > 1) {
            curr = curr.next;
            i--;
        }
        
        if (curr.next != null) {
            curr.next = curr.next.next;
        }
        
        return head;
    }
}
