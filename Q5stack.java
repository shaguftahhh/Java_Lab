import java.util.*;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int[] stack = new int[n];
        int top = -1;

        for (int i = 0; i < n; i++) {

            String s = sc.next();

            if (s.equals("+")) {
                stack[++top] = stack[top - 1] + stack[top - 2];
            }
            else if (s.equals("D")) {
                stack[++top] = 2 * stack[top - 1];
            }
            else if (s.equals("C")) {
                top--;
            }
            else {
                stack[++top] = Integer.parseInt(s);
            }
        }

        int sum = 0;

        for (int i = 0; i <= top; i++) {
            sum += stack[i];
        }

        System.out.println(sum);
    }
}