
import java.util.*;

public class Q9 {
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

        int target = sc.nextInt();
        Node left = head;
        Node right = tail;
        boolean found = false;

        while (left != null && right != null
                && left != right && left.prev != right) {
            int sum = left.data + right.data;

            if (sum == target) {
                System.out.println(left.data + " " + right.data);
                found = true;
                left = left.next;
                right = right.prev;
            } else if (sum < target) {
                left = left.next;
            } else {
                right = right.prev;
            }
        }

        if (!found) {
            System.out.println("-1");
        }

        sc.close();
    }
}
