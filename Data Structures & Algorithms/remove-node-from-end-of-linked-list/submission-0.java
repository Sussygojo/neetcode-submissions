class Solution {
    public ListNode removeNthFromEnd(ListNode head, int n) {
        ListNode curr = head;
        ListNode prev = null;
        int size = 0;
        while(curr != null){
            ListNode nextNode = curr.next;
            curr.next = prev;
            prev = curr;
            curr = nextNode;
            size++;
        }
        head = prev;
        int i = 1;
        prev = null;
        while(head != null){
            ListNode nextNode = head.next;
            if(i == n){
                head = nextNode;
                i++;
                continue;
            }
            head.next = prev;
            prev = head;
            head = nextNode;
            i++;
        }
        return prev;
    }
}