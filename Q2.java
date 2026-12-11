import java.util.Scanner;

public class Q2 {
    

    static class Node {
        int data;
        Node prev, next;

        Node(int value) {
            data = value;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        Node head = null;
        Node tail = null;

        
        for (int i = 0; i < n; i++) {
            int value = sc.nextInt();

            Node newNode = new Node(value);

            if (head == null) {
                head = newNode;
                tail = newNode;
            } else {
                tail.next = newNode;
                newNode.prev = tail;
                tail = newNode;
            }
        }

        int x = sc.nextInt();
        int y = sc.nextInt();

        
        Node first = new Node(x);

        if (head == null) {
            head = first;
            tail = first;
        } else {
            first.next = head;
            head.prev = first;
            head = first;
        }

        // Insert at end
        Node last = new Node(y);

        if (tail == null) {
            head = last;
            tail = last;
        } else {
            tail.next = last;
            last.prev = tail;
            tail = last;
        }

 
        Node temp = head;

        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }

        System.out.println();


        temp = tail;

        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.prev;
        }

        sc.close();
    }
}
