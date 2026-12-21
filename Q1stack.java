import java.util.*;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int q = sc.nextInt();
        int[] stack = new int[q];
        int top = -1;

        while (q-- > 0) {
            String op = sc.next();

            if (op.equals("push")) {
                int x = sc.nextInt();
                stack[++top] = x;
            }
            else if (op.equals("pop")) {
                if (top == -1)
                    System.out.println(-1);
                else
                    System.out.println(stack[top--]);
            }
            else if (op.equals("peek")) {
                if (top == -1)
                    System.out.println(-1);
                else
                    System.out.println(stack[top]);
            }
        }
    }
}