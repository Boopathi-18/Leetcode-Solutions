import java.util.*;

public class Main {

    static class MinStack {

        Stack<Integer> st = new Stack<>();
        Stack<Integer> minSt = new Stack<>();

        public void push(int val) {
            st.push(val);

            if (minSt.isEmpty() || val <= minSt.peek()) {
                minSt.push(val);
            }
        }

        public void pop() {
            int x = st.pop();

            if (x == minSt.peek()) {
                minSt.pop();
            }
        }

        public int top() {
            return st.peek();
        }

        public int getMin() {
            return minSt.peek();
        }
    }

    public static void main(String[] args) {

        MinStack obj = new MinStack();

        obj.push(-2);
        obj.push(0);
        obj.push(-3);

        System.out.println(obj.getMin());

        obj.pop();

        System.out.println(obj.top());
        System.out.println(obj.getMin());
    }
}