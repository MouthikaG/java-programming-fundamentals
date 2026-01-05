import java.util.Scanner;

public class StackArray {   // ✅ class name matches file name

    private int maxSize;
    private int[] stackArray;
    private int top;

    public void initialize(int size) {
        maxSize = size;
        stackArray = new int[maxSize];
        top = -1;
    }

    public void push(int value) {
        if (top == maxSize - 1) {
            System.out.println("Stack overflow");
            return;
        }
        stackArray[++top] = value;
        System.out.println(value + " pushed into the stack");
    }

    public void pop() {
        if (top == -1) {
            System.out.println("Stack underflow");
            return;
        }
        int poppedElement = stackArray[top--];
        System.out.println(poppedElement + " popped from the stack");
    }

    public int peek() {   // 🔹 renamed from top() → peek() (DSA standard)
        if (top == -1) {
            System.out.println("Stack is empty");
            return -1;
        }
        return stackArray[top];
    }

    public void displayStack() {
        if (top == -1) {
            System.out.println("Stack is empty");
        } else {
            System.out.print("Current stack: ");
            for (int i = 0; i <= top; i++) {
                System.out.print(stackArray[i] + " ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the size of the stack: ");
        int size = scanner.nextInt();

        StackArray stack = new StackArray();
        stack.initialize(size);

        while (true) {
            System.out.println("\n1. Push");
            System.out.println("2. Pop");
            System.out.println("3. Peek");
            System.out.println("4. Display Stack");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            int choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter value to push: ");
                    stack.push(scanner.nextInt());
                    break;

                case 2:
                    stack.pop();
                    break;

                case 3:
                    System.out.println("Top element: " + stack.peek());
                    break;

                case 4:
                    stack.displayStack();
                    break;

                case 5:
                    System.out.println("Exiting program...");
                    scanner.close();
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
