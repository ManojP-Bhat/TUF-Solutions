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
    public ListNode addOne(ListNode head) {
        head=reverse(head);
        ListNode temp=head;
        int carry=1;
        while(temp!=null){
            int sum=temp.val+carry;
            carry=sum/10;
            temp.val=sum%10;
            if(carry==0){
                break;
            }
            if(temp.next==null&&carry!=0){
                temp.next=new ListNode(carry);
                break;
            }
            temp=temp.next;
        }
        head=reverse(head);
        return head;
    }
    private ListNode reverse(ListNode head){
        ListNode prev=null;
        ListNode current=head;
        ListNode next=null;
        while(current!=null){
            next=current.next;
            current.next=prev;
            prev=current;
            current=next;
        }
        return prev;
    }
}