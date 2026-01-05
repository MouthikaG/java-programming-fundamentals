import java.util.Scanner;
class StackProgram {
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

    public int top() {
        if (top == -1) {
            System.out.println("Stack is empty");
            return -1;
        }
        return stackArray[top];
    }

    public boolean isEmpty() {
        return (top == -1);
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

        System.out.println("Enter the size of the stack: ");
        int size = scanner.nextInt();

        StackProgram stack = new StackProgram();
        stack.initialize(size);

        boolean exit = false;
        while (!exit) {
            System.out.println("\nSelect an option:");
            System.out.println("1. Push");
            System.out.println("2. Pop");
            System.out.println("3. View Top");
            System.out.println("4. Display Stack");
            System.out.println("5. Exit");

            int choice = scanner.nextInt();
            switch (choice) {
                case 1:
                    System.out.print("Enter the value to push: ");
                    int value = scanner.nextInt();
                    stack.push(value);
                    stack.displayStack(); // Show current stack after pushing
                    break;
                case 2:
                    System.out.print("Enter the value to pop: ");
                    int popValue = scanner.nextInt();
                    stack.pop(); // Remove the top element, regardless of value
                    stack.displayStack(); // Show current stack after popping
                    break;
                case 3:
                    System.out.println("Top element of the stack: " + stack.top());
                    break;
                case 4:
                    stack.displayStack();
                    break;
                case 5:
                    System.out.println("Exiting program...");
                    exit = true;
                    break;
                default:
                    System.out.println("Invalid option, please try again.");
            }
        }

        scanner.close();
    }
}
