// https://www.geeksforgeeks.org/problems/find-the-first-node-of-loop-in-linked-list--170645/1?source=explore

/*
class Node {
    int data;
    Node next;

    Node(int x)
    {
        data = x;
        next = null;
    }
};
*/

class Solution {
    public int cycleStart(Node head) {
        // code here
        Node slow=head;
        Node fast=head;
        boolean isTrue=false;
        while(fast!=null && fast.next!=null){
            slow=slow.next;
            fast=fast.next.next;
            if(slow==fast){
                isTrue=true;
                break;
            }
        }
        if(isTrue==false) return -1;
        slow=head;
        while(slow!=fast){
            slow=slow.next;
            fast=fast.next;
        }
        return slow.data;
    }
}
