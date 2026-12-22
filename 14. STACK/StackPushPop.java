public class StackPushPop {
    int[] stack = new int[5];
    int top = -1;

    void push(int value) {
        if (top == stack.length - 1) {
            System.out.println("Stack Overflow");
            return;
        }
        stack[++top] = value;
        System.out.println("Pushed: " + value);
    }

    void pop() {
        if (top == -1) {
            System.out.println("Stack Underflow");
            return;
        }
        System.out.println("Popped: " + stack[top--]);
    }

    public static void main(String[] args) {
        StackPushPop s = new StackPushPop();
        s.push(10);
        s.push(20);
        s.pop();
        s.pop();
        s.pop();
    }
}
