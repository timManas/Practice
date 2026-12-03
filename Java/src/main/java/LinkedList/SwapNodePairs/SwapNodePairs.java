package LinkedList.SwapNodePairs;

public class SwapNodePairs {
    public static void main(String [] args) {

        ListNode node1 = new ListNode(1);
        ListNode node2 = new ListNode(2);
        ListNode node3 = new ListNode(3);
        ListNode node4 = new ListNode(4);

        node1.next = node2;
        node2.next = node3;
        node3.next = node4;

        System.out.println("Swap Nodes: " + swapPairs(node1) + "\n");

    }


    public static ListNode swapPairs(ListNode node) {
        ListNode head = null;
        ListNode prevNode = null;
        while (node != null) {
            ListNode current = node;
            System.out.println("node: " + node.val);

            ListNode nextNode = current.next == null ? null : current.next;
            ListNode nextNextNode = nextNode.next == null ? null : nextNode.next;


            if (prevNode == null)
                prevNode = nextNode;


            prevNode.next = nextNode;
            nextNode.next = current;
            current.next = nextNextNode;

            if (head == null)
                head = nextNode;

            node = nextNextNode;
        }

        System.out.println("Print Reversed");

        while (head != null) {
            System.out.println("    Head: " + head.val);
            head = head.next;
        }

        return head;
    }

}
