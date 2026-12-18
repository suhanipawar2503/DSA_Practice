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
    public ListNode deleteDuplicates(ListNode head) {

        if(head==null || head.next==null){
            return head;
        }
        ListNode ans = head;
        ListNode temp = head.next;

        while(temp!=null){

            if(ans.val != temp.val)
            {
                ans.next=temp;
                ans=ans.next;
            }
            temp=temp.next;
        }

        ans.next=null;
        
        return head;
        
    }
}