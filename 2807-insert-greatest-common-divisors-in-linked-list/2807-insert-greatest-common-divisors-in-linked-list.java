class Solution {

    public int gcd(int a, int b) {

        while (b != 0) {

            int temp = b;
            b = a % b;
            a = temp;
        }

        return a;
    }

    public ListNode insertGreatestCommonDivisors(
        ListNode head
    ) {

        ListNode curr = head;

        while (curr != null && curr.next != null) {

            int value = gcd(curr.val, curr.next.val);

            ListNode newNode = new ListNode(value);

            newNode.next = curr.next;

            curr.next = newNode;

            curr = newNode.next;
        }

        return head;
    }
}
