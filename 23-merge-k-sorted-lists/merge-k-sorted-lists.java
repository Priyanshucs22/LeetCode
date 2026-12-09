class Solution {
    public ListNode mergeKLists(ListNode[] lists) {
        PriorityQueue<Integer> q = new PriorityQueue<>();

        for (ListNode node : lists) {
            while (node != null) {
                q.offer(node.val);
                node = node.next;
            }
        }

        ListNode head = new ListNode(0);
        ListNode temp = head;

        while (!q.isEmpty()) {
            temp.next = new ListNode(q.poll());
            temp = temp.next;
        }

        return head.next;
    }
}