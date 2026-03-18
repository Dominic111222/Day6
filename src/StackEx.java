import java.util.Stack;
//public class StackEx {
//public static void main(String[] args) {
//	Stack<Integer> stack = new Stack<>();
//	stack.push(10);
//	stack.push(20);
//	stack.push(30);
//	
//	System.out.println(stack.pop());
//	System.out.println(stack.peek());
	
	class StackExample {

	    int top = -1;
	    int size = 5;
	    int[] stack = new int[size];

	    void push(int x) {
	        if (top == size - 1) {
	            System.out.println("Stack Overflow");
	        } else {
	            stack[++top] = x;
	        }
	    }

	    int pop() {
	        if (top == -1) {
	            System.out.println("Stack Underflow");
	            return -1;
	        } else {
	            return stack[top--];
	        }
	    }

	    void display() {
	        if (top == -1) {
	            System.out.println("Stack is empty");
	        } else {
	            for (int i = top; i >= 0; i--) {
	                System.out.print(stack[i] + " ");
	            }
	            System.out.println();
	        }
	    }

	    public static void main(String[] args) {
	        StackExample s = new StackExample();

	        s.push(10);
	        s.push(20);
	        s.push(30);

	        s.display();

	        System.out.println("Popped: " + s.pop());

	        s.display();
	    }
	}