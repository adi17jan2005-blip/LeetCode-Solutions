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
        
       ListNode temp=head;
       List<Integer> arr= new ArrayList<>();
       if(head==null)
       {
        return head;
       }
       
       while(temp!=null)
       {
        arr.add(temp.val);
        if(temp.next==null || temp.next.next==null)break;
        temp=temp.next.next;
       }
       temp=head.next;
       while(temp!=null)
       {
        arr.add(temp.val);
        if(temp.next==null || temp.next.next==null)break;
        temp=temp.next.next;
       }
       temp=head;
       for(int i =0;i<arr.size();i++)
       {
            temp.val=arr.get(i);
            temp=temp.next;
       }
       return head;
        
    }
}