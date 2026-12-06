public class Main {
    public static void main(String[] args) {
        Stack stack = new Stack();

        System.out.println("===== BASIC STACK OPERATIONS =====");
        stack.push(10);
        stack.push(20);
        stack.push(30);

        System.out.print("Stack elements: ");
        stack.display();

        System.out.println("Top element: " + stack.peek());

        stack.pop();

        System.out.print("Stack after pop: ");
        stack.display();

        System.out.println("Stack size: " + stack.size());
        System.out.println("Is Stack empty? " + stack.isEmpty());

        stack.pop();
        stack.pop();

        System.out.println("Is Stack empty? " + stack.isEmpty());
        stack.pop(); // Tests Stack Underflow.

        System.out.println("\n===== ADDITIONAL CHALLENGES =====");

        String original = "HELLO";
        System.out.println("Original string: " + original);
        System.out.println("Reversed string: " + Stack.reverseString(original));

        String word = "MADAM";
        System.out.println("Is " + word + " a palindrome? "
                + Stack.isPalindrome(word));

        Stack stack2 = new Stack();
        stack2.push(1);
        stack2.push(2);
        stack2.push(3);

        System.out.print("Original stack: ");
        stack2.display();

        stack2.reverseStack();

        System.out.print("Reversed stack: ");
        stack2.display();

        Stack stack3 = new Stack();
        stack3.push(10);
        stack3.push(20);
        stack3.push(30);
        stack3.push(40);
        stack3.push(50);

        System.out.print("Stack for middle-element test: ");
        stack3.display();
        System.out.println("Middle element: " + stack3.findMiddle());

        System.out.println("\n===== EDGE CASE TESTS =====");
        Stack emptyStack = new Stack();
        System.out.println("Empty stack? " + emptyStack.isEmpty());
        System.out.println("Empty stack size: " + emptyStack.size());
        System.out.println("Peek on empty stack: " + emptyStack.peek());

        Stack negativeStack = new Stack();
        negativeStack.push(-5);
        negativeStack.push(0);
        System.out.print("Stack with negative and zero values: ");
        negativeStack.display();
        System.out.println("Top element: " + negativeStack.peek());
    }
}
