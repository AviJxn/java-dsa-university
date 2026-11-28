/** Main class: demonstrates the required operations and challenge solutions. */
public class Main {
    public static void main(String[] args) {
        System.out.println("=== Basic Stack Operations ===");
        Stack stack = new Stack();

        stack.push(10);
        System.out.println("10 inserted");
        stack.push(20);
        System.out.println("20 inserted");
        stack.push(30);
        System.out.println("30 inserted");

        System.out.print("display(): ");
        stack.display();

        System.out.println("peek(): " + stack.peek());

        Integer removed = stack.pop();
        if (removed != null) {
            System.out.println(removed + " removed");
        }

        System.out.print("display(): ");
        stack.display();
        System.out.println("size(): " + stack.size());
        System.out.println("isEmpty(): " + stack.isEmpty());

        removed = stack.pop();
        if (removed != null) {
            System.out.println(removed + " removed");
        }
        removed = stack.pop();
        if (removed != null) {
            System.out.println(removed + " removed");
        }

        System.out.println("isEmpty(): " + stack.isEmpty());
        System.out.print("pop() on empty stack: ");
        stack.pop(); // Tests the required underflow condition.
        System.out.println("peek() on empty stack: " + stack.peek());
        System.out.print("display() on empty stack: ");
        stack.display();

        System.out.println("\n=== Additional Challenges ===");
        String word = "hello";
        System.out.println("Reverse of '" + word + "': "
                + StackChallenges.reverseString(word));

        System.out.println("'madam' is palindrome: "
                + StackChallenges.isPalindrome("madam"));
        System.out.println("'hello' is palindrome: "
                + StackChallenges.isPalindrome("hello"));
        System.out.println("Empty string is palindrome: "
                + StackChallenges.isPalindrome(""));

        Stack original = new Stack();
        original.push(10);
        original.push(20);
        original.push(30);
        System.out.print("Original stack (top to bottom): ");
        original.display();

        Stack reversed = StackChallenges.reverseStackUsingAnotherStack(original);
        System.out.print("Reversed stack (top to bottom): ");
        reversed.display();
        System.out.println("Original stack after transfer is empty: "
                + original.isEmpty());

        Stack oddStack = new Stack();
        oddStack.push(1);
        oddStack.push(2);
        oddStack.push(3);
        oddStack.push(4);
        oddStack.push(5);
        System.out.println("Middle of odd-sized stack: " + oddStack.findMiddle());

        Stack evenStack = new Stack();
        evenStack.push(1);
        evenStack.push(2);
        evenStack.push(3);
        evenStack.push(4);
        System.out.println("Middle of even-sized stack (second from top): "
                + evenStack.findMiddle());
        System.out.println("Middle of empty stack: " + stack.findMiddle());
    }
}
