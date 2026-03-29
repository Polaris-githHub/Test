package dataStructure1;

public class Test {
    static void main() {

        MySingleList mySingleList = new MySingleList();

        MySingleList.addFirst(1);
        MySingleList.addFirst(2);
        MySingleList.addFirst(3);
        MySingleList.addFirst(4);
        MySingleList.addFirst(5);
        MySingleList.addFirst(6);

        mySingleList.show();

        mySingleList.reverseList();

        System.out.println("");
        mySingleList.show();


        mySingleList.initIntersectingLists(); // 初始化相交链表
        // 调用方法
        ListNode ret = mySingleList.getIntersectionNode();
        // 安全访问：检查 ret 是否为 null
        if (ret != null) {
            System.out.println("相交节点的值: " + ret.val);
        } else {
            System.out.println("无相交节点");
        }

    }

}
