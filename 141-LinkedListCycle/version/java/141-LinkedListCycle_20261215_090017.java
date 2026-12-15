// Last updated: 12/15/2026, 9:00:17 AM
1public class Solution {
2    public boolean hasCycle(ListNode head) {
3
4        ListNode slow = head;
5        ListNode fast = head;
6
7        while (fast != null && fast.next != null) {
8
9            slow = slow.next;
10            fast = fast.next.next;
11
12            if (slow == fast) {
13                return true;
14            }
15        }
16
17        return false;
18    }
19}