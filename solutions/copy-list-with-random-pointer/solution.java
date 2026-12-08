/*
// Definition for a Node.
class Node {
    int val;
    Node next;
    Node random;

    public Node(int val) {
        this.val = val;
        this.next = null;
        this.random = null;
    }
}
*/

class Solution {
    public Node copyRandomList(Node head) {
        HashMap <Node,Node>  map = new HashMap<>();
        Node dummyNode = new Node(0);
        Node curr = dummyNode;
        Node currOg = head;

        while(currOg!=null){
            curr.next =  new Node(currOg.val);
            map.put(currOg , curr.next);
            curr = curr.next;
            currOg = currOg.next;
        }
        curr = dummyNode.next;
        currOg = head;
        while(curr!=null){
            curr.random = map.get(currOg.random);
            curr = curr.next;
            currOg = currOg.next;
        }

        return dummyNode.next;

    }
}