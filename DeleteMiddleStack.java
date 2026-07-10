
import java.util.Stack;

public class DeleteMiddleStack {

    static void deleteMiddle(Stack<Integer> st, int k) {

        // Base Case: Middle element mil gaya
        if (k == 0) {
            st.pop();
            return;
        }

        // Top element save karo
        int temp = st.pop();

        // Recursive call
        deleteMiddle(st, k - 1);

        // Element wapas push karo
        st.push(temp);
    }

    public static void main(String[] args) {

        Stack<Integer> st = new Stack<>();

        st.push(1);
        st.push(2);
        st.push(3);
        st.push(4);
        st.push(5);

        System.out.println("Original Stack : " + st);

        int k = st.size() / 2;   // Middle index from top

        deleteMiddle(st, k);

        System.out.println("After Deletion : " + st);
    }
}