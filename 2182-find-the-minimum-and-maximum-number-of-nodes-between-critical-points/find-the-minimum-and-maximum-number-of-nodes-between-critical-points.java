/**
 * Definition for singly-linked list.
 * public class ListNode {
 * int val;
 * ListNode next;
 * ListNode() {}
 * ListNode(int val) { this.val = val; }
 * ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    public int[] nodesBetweenCriticalPoints(ListNode head) {
        int[] ans = new int[] { -1, -1 };
        if (head == null || head.next == null || head.next.next == null) {
            return ans;
        }
        ListNode t = head.next;
        ListNode pre = head;
        int idx = 1;
        ArrayList<Integer> l = new ArrayList<>();
        while (t.next != null) {
            if (t.val > pre.val && t.val > t.next.val)
                l.add(idx);
            if (t.val < pre.val && t.val < t.next.val)
                l.add(idx);
            idx++;
            pre = t;
            t = t.next;
        }
        if (l.size() < 2)
            return ans;

        ans[1] = l.get(l.size() - 1) - l.get(0);
        int min = Integer.MAX_VALUE;

        for (int i = 1; i < l.size(); i++) {
            min = Math.min(l.get(i) - l.get(i - 1), min);
        }
        ans[0] = min;
        return ans;
    }
}