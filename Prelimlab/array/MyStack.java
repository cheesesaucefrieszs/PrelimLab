public class MyStack {
    private String[] stack;
    private int top;

    public MyStack(int capacity) {
        stack = new String[capacity];
        top = -1;
    }

    public void push(String value) {
        if (top < stack.length - 1) {
            stack[++top] = value;
        } else {
            System.out.println("Stack is full");
        }
    }

    public String pop() {
        if (top >= 0) {
            return stack[top--];
        } else {
            System.out.println("Stack is empty");
            return null;
        }
    }

    public String peek() {
        if (top >= 0) {
            return stack[top];
        } else {
            System.out.println("Stack is empty");
            return null;
        }
    }

    public void display() {
        if (top == -1) {
            System.out.println("Stack is empty");
            return;
        }
        System.out.print("Top -> ");
        for (int i = top; i >= 0; i--) {
            System.out.print(stack[i] + " ");
        }
        System.out.println("<- Bottom");
    }

    public static void main(String[] args) {
        MyStack stack = new MyStack(5);
        stack.push("10");
        stack.push("20");
        stack.push("30");
        stack.push("40");
        stack.push("50");
        stack.push("60");
        stack.display();
        System.out.println("Peek: " + stack.peek());
        stack.pop();
        stack.display();
    }
}
