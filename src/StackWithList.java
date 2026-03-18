import java.util.ArrayList;

class StackExample1 {
    ArrayList<Integer> stack = new ArrayList<>();
    int size = 5;

    void push(int x) {
        if (stack.size() == size) {
            System.out.println("Stack Overflow");
        } else {
            stack.add(x); 
        }
    }

    int pop() {
        if (stack.size() == 0) {
            System.out.println("Stack Underflow");
            return -1;
        } else {
            return stack.remove(stack.size() - 1); 
        }
    }

    void display() {
        if (stack.size() == 0) {
            System.out.println("Stack is empty");
        } else {
            for (int i = stack.size() - 1; i >= 0; i--) {
                System.out.print(stack.get(i) + " ");
            }
            System.out.println();
        }
    }
public class StackWithList{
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
}