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
    public ListNode removeNthFromEnd(ListNode head, int n) {

        int count = countList(head);

        int position = count - n + 1;

        if(position == 0){
            return head.next;
        }

        ListNode temp = head;

        for(int i = 0; i < position - 1; i++){
            temp = temp.next;
        }

        ListNode todeleted = temp.next;
        temp.next = todeleted.next;
        todeleted = null;

        return head;
    }

    public int countList(ListNode head){

        int count = -1;

        ListNode temp = head;

        while(temp != null){
            count++;
            temp = temp.next;
        }

        return count;
    }
}