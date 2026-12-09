
class Solution {
    public ListNode deleteDuplicates(ListNode head) {
        if (head == null || head.next == null) {
            return head;
        }

        ListNode l1 = head;
        ListNode l2 = head.next;

        while (l2 != null) {
            if (l1.val != l2.val) {
                l1.next = l2;
                l1 = l2;
            }
            l2 = l2.next;
        }
        l1.next = null;
        return head;
    }
}
