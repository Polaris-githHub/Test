package dataStructure1;

public class LinkListClass {
    public static ListNode removeElements(ListNode head, int val) {

        if (head == null) {
            return head;
        }

        ListNode prev = head;
        ListNode cur = head.next;
        while (cur != null) {
            if (cur.val == val) {
                prev.next = cur.next;
                cur = cur.next;
            } else {
                cur = cur.next;
                prev = prev.next;
            }
        }

        if (head.val == val) {
            head = head.next;
        }
        return head;
    }
}
