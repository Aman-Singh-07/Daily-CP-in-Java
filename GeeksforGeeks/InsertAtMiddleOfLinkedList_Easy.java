// https://www.geeksforgeeks.org/problems/insert-in-middle-of-linked-list/1

/* Structure of a linked list node
class Node {
    int data;
    Node next;

    public Node(int data){
        this.data = data;
        this.next = null;
    }
}
*/

class Solution {
    public Node insertInMiddle(Node head, int x) {
        // code here
        if(head==null) return new Node(x);
        Node ptr=head;
        Node fast=head;
        while(fast.next!=null && fast.next.next!=null){
            ptr=ptr.next;
            fast=fast.next.next;
        }
        Node newNode=new Node(x);
        newNode.next=ptr.next;
        ptr.next=newNode;
        return head;
    }
}
