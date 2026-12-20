/*Definition of singly linked list:
class ListNode {
    int val;
    ListNode next;

    ListNode() {
        val = 0;
        next = null;
    }

    ListNode(int data1) {
        val = data1;
        next = null;
    }

    ListNode(int data1, ListNode next1) {
        val = data1;
        next = next1;
    }
}
 */

class Solution {
    public boolean hasCycle(ListNode head) {
        ListNode temp=head;
        HashSet<ListNode> hash=new HashSet<>();
        while(temp!=null){
            if(hash.contains(temp)){
                return true;
            }
            hash.add(temp);
            temp=temp.next;
        }
        return false;
    }
}