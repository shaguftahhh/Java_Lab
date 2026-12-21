
import java.util.*;

public class Q10 {
    static class Node {
        int data;
        Node prev, next;

        Node(int data) {
            this.data = data;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        Node head = null, tail = null;

        for (int i = 0; i < n; i++) {
            Node newNode = new Node(sc.nextInt());

            if (head == null) {
                head = tail = newNode;
            } else {
                tail.next = newNode;
                newNode.prev = tail;
                tail = newNode;
            }
        }

        int k = sc.nextInt();

        if (n > 0) {
            k = k % n;

            if (k != 0) {
                Node newHead = head;

                for (int i = 0; i < k; i++) {
                    newHead = newHead.next;
                }

                Node newTail = newHead.prev;

                tail.next = head;
                head.prev = tail;

                newTail.next = null;
                newHead.prev = null;

                head = newHead;
                tail = newTail;
            }
        }

        Node current = head;
        while (current != null) {
            System.out.print(current.data + " ");
            current = current.next;
        }
        System.out.println();

        current = tail;
        while (current != null) {
            System.out.print(current.data + " ");
            current = current.prev;
        }
        System.out.println();

        sc.close();
    }
}
