import java.util.Scanner;

public class Q4 {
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
        Node current = head;

        for (int i = 1; i < k; i++) {
            current = current.next;
        }

        if (current.prev != null) {
            current.prev.next = current.next;
        } else {
            head = current.next;
        }

        if (current.next != null) {
            current.next.prev = current.prev;
        }

        if (head == null) {
            System.out.println("Empty");
        } else {
            current = head;
            while (current != null) {
                System.out.print(current.data + " ");
                if (current.next == null) tail = current;
                current = current.next;
            }
            System.out.println();

            while (tail != null) {
                System.out.print(tail.data + " ");
                tail = tail.prev;
            }
            System.out.println();
        }

        sc.close();
    }
}
