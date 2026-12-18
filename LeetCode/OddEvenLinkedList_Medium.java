// https://leetcode.com/problems/odd-even-linked-list/description/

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
    public ListNode oddEvenList(ListNode head) {
        if(head==null) return head;
        ListNode even=head.next;
        ListNode ptr=even;
        ListNode odd=head;
        while(even!=null && odd.next!=null){
            odd.next=even.next;
            if(odd.next!=null){
                even.next=odd.next.next;
                even=even.next;
                odd=odd.next;
            }
        }
        odd.next=ptr;
        return head;

    }
}
