package dataStructure1;

import java.util.ArrayList;
import java.util.List;

public class Math {

    static void main() {
    }

    public static ListNode getIntersectionNode(ListNode headA, ListNode headB) {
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

    public  ListNode getIntersectionNode1(ListNode headA, ListNode headB) {
        while (headA != null) {
            headA = headA.next;
            ListNode cur = headB;
            while (cur != null) {
                headB = cur.next;
            }
            if (headA.val == cur.val) {
                return cur;
            }else {
                return null;
            }
        }
        return null;
    }
}


class Solution1 {


    public void moveZeroes(int[] nums) {
        List<Integer> list = new ArrayList<>();

        for (int i : nums){
            if (i != 0){
                list.add(i);
            }
        }

        for (int j =0;j < list.size();j++){
            nums[j] = list.get(j);
        }

        for (int j = list.size(); j < nums.length; j++){
            nums[j] = 0;
        }

    }
}
