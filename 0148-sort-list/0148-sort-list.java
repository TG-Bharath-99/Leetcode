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
class Solution{
    ListNode Middle(ListNode head){
        ListNode slow=head;
        ListNode fast=head;
        while(fast!=null && fast.next!=null && fast.next.next!=null){
            slow=slow.next;
            fast=fast.next.next;
        }
        return slow;
    }
    ListNode sort(ListNode l1,ListNode l2){
        ListNode ans=new ListNode(3162);
        ListNode dummy=ans;
        while(l1!=null && l2!=null){
            if(l1.val<l2.val){
                ans.next=l1;
                l1=l1.next;
            }
            else{
                ans.next=l2;
                l2=l2.next;
            }
            ans=ans.next;
        }
        while(l1!=null){
            ans.next=l1;
            l1=l1.next;
            ans=ans.next;
        }
        while(l2!=null){
            ans.next=l2;
            l2=l2.next;
            ans=ans.next;
        }
        return dummy.next;
    }
    public ListNode sortList(ListNode head){
        if(head==null || head.next==null) return head;
        ListNode low=head;
        ListNode mid=Middle(low);
        ListNode high=mid.next;
        mid.next=null;
        ListNode left=sortList(low);
        ListNode right=sortList(high);
        return sort(left,right);
    }
}