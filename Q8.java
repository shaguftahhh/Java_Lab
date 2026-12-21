

import java.util.*;

public class Q8 {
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

        Node left = head;
        Node right = tail;
        boolean palindrome = true;

        while (left != null && right != null
                && left != right && left.prev != right) {
            if (left.data != right.data) {
                palindrome = false;
                break;
            }

            left = left.next;
            right = right.prev;
        }

        System.out.println(palindrome ? "Yes" : "No");

        sc.close();
    }
}
