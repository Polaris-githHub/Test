package dataStructure1;

public class MySingleList {

    // 头指针，指向链表的第一个节点
    public static ListNode head;
    public static ListNode headA;
    public static ListNode headB;

    public MySingleList() {
        this.head = null; // 初始化时链表为空
    }

    // 2. 修改为实例方法 (去掉 static)，并直接操作成员变量 head
    public static void addFirst(int data) {
        ListNode node = new ListNode(data);

        // 新节点的 next 指向当前的头节点
        node.next = head;

        // 更新头节点为新节点
        head = node;
    }

    public void show() {
        ListNode cur = head;
        while (cur != null) {
            System.out.print(cur.val + " ");
            cur = cur.next;
        }
    }

    public ListNode reverseList() {
        if (head == null) {
            return head;
        }
        ListNode cur = head.next;
        head.next = null;
        while (cur != null) {
            ListNode temp = cur.next;
            cur.next = head;
            head = cur;
            cur = temp;
        }
        return head;
    }


    public ListNode getIntersectionNode() {
        ListNode pA = headA;
        while (pA != null) {

            ListNode pB = headB;
            while (pB != null) {

                if (pA == pB) {
                    return pA;
                }
                pB = pB.next;
            }
            pA = pA.next;
        }
        return null;
    }

    // 构建相交链表
    public void initIntersectingLists() {
        // 公共部分：3 -> 4 -> 5
        ListNode common = new ListNode(3);
        common.next = new ListNode(4);
        common.next.next = new ListNode(5);

        // 链表 A：1 -> 2 -> 3 -> 4 -> 5
        headA = new ListNode(1);
        headA.next = new ListNode(2);
        headA.next.next = common; // 连接公共部分

        // 链表 B：9 -> 3 -> 4 -> 5（从节点 3 开始相交）
        headB = new ListNode(9);
        headB.next = common; // 连接公共部分
    }


}
