import java.util.Stack;

public class reverseStack {
    public static void reverse(Stack<Integer> s) {
        if(s.isEmpty()) {
            return;
        }
        int top = s.pop();
        reverse(s);
        pushAtBottom(s, top);
    }

    public static void pushAtBottom(Stack<Integer> s, int num) {
        if(s.isEmpty()) {
            s.push(num);
            return;
        }
        int top = s.pop();
        pushAtBottom(s, num);
        s.push(top);
    }
    public static void main(String[] args) {
        Stack<Integer> st = new Stack<>();
        st.push(10);
        st.push(22);
        st.push(15);
        reverse(st);
        while(!st.isEmpty()) {
            System.out.println(st.pop());
        }
    }
}
