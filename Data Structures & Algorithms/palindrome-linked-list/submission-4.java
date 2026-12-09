
class Solution {
    public boolean isPalindrome(ListNode head) {
        if (head == null || head.next == null)
            return true;

        ListNode slow = head;
        ListNode fast = head;

        while (fast.next != null && fast.next.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        ListNode splitList = new ListNode();
        ListNode curr = slow.next;
        ListNode prev = null;

        slow.next = null;

        while (curr != null) {
            ListNode temp = curr.next;
            curr.next = prev;
            prev = curr;
            curr = temp;
        }

        while (prev != null) {
            if (prev.val == head.val) {
                prev = prev.next;
                head = head.next;
            } else {
                return false;
            }
        }

        return true;
    }
}