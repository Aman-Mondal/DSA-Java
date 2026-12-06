import java.util.Stack;

public class reverseStr {
    public static String revStack(String str) {
        if( str.length() == 0) {
            return "";
        }
        Stack<Character> st = new Stack<>();
        for(int i=0;i<str.length();i++) {
            st.push(str.charAt(i));
        }
        StringBuilder sb = new StringBuilder("");
        while(!st.isEmpty()) {
            sb.append(st.pop());
        }
        return sb.toString();
    }

    public static void main(String[] args) {
        String str = "alpha";
        System.out.println(revStack(str));
    }
}
