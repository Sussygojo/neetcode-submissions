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

// class Solution {
//     public boolean hasCycle(ListNode head) {
//         Set<ListNode> set = new HashSet<>();
//         ListNode curr = head;
//         while(curr != null){
//             if(set.contains(curr)){
//                 return true;
//             }
//             set.add(curr);
//             curr = curr.next;
//         }
//         return false;
//     }
// }
// fast and slow pointers.
class Solution {
    public boolean hasCycle(ListNode head) {
        if(head == null){
            return false;
        }
        ListNode curr = head;
        ListNode slow = curr;
        ListNode fast = curr.next;
        if(fast == null){
            return false;
        }
        if(fast.next != null){
            fast = fast.next;
        }
        while(slow != null && fast != null){
            if(slow == fast){
                return true;
            }
            slow = slow.next;
            if(fast.next != null){
                if(fast.next.next != null){
                    fast = fast.next.next;
                } else {
                    return false;
                }
            } else {
                return false;
            }

        }
        return false;
    }
}
