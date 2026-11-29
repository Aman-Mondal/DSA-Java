import java.util.Stack;

public class pushAtBottom {
    public static void pushBottom(Stack<Integer> S, int data) {
        if(S.isEmpty()) {
            S.push(data);
            return;
        }
        int top = S.pop();
        pushBottom(S, data);
        S.push(top);
        return;
    }

    public static void main(String[] args) {
        Stack<Integer> S = new Stack<>();
        S.push(12);
        S.push(02);
        S.push(45);
        S.push(02);
        S.push(74);
        S.push(54);
        pushBottom(S, 33);
        while(!S.isEmpty()) {
            System.out.println(S.pop());
        }
    }
}
