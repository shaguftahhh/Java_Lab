import java.util.*;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String s = sc.nextLine();

        StringBuilder st = new StringBuilder();

        for (char ch : s.toCharArray()) {

            int n = st.length();

            if (n > 0 && st.charAt(n - 1) == ch) {
                st.deleteCharAt(n - 1);
            }
            else {
                st.append(ch);
            }
        }

        System.out.println(st);
    }
}