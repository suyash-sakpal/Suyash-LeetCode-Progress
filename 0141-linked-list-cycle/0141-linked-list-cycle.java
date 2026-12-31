/**
 * Definition for singly-linked list.
 * class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode(int x) {
 *         val = x;
 *         next = null;
 *     }
 * }
 */
public class Solution {
    public boolean hasCycle(ListNode head) {
        //base condition
        if(head == null || head.next == null){

            return false;
        }
    //declare the fast and slow node to check the cycle
        ListNode first;
        ListNode slow;
        first=slow=head;
        do{
            //first will traverse fast one node ahead of slow
            first=first.next.next;
            slow=slow.next;
            
            //if they meet then cycle is exit
            if(first==slow){
                return true;
            }
        }
        //stoping condition of while
        while(first!=null&&first.next!=null );
        return false;
    }
}