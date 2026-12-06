public class Stack {
    private Node top;
    private int count;

    public Stack() {
        top = null;
        count = 0;
    }

    // Insert an element at the top of the stack.
    public void push(int data) {
        Node newNode = new Node(data);
        newNode.next = top;
        top = newNode;
        count++;
        System.out.println(data + " inserted");
    }

    // Remove and return the top element.
    public int pop() {
        if (isEmpty()) {
            System.out.println("Stack Underflow");
            return -1;
        }

        int removedData = top.data;
        top = top.next;
        count--;
        System.out.println(removedData + " removed");
        return removedData;
    }

    // Return the top element without removing it.
    public int peek() {
        if (isEmpty()) {
            System.out.println("Stack is empty");
            return -1;
        }
        return top.data;
    }

    public boolean isEmpty() {
        return top == null;
    }

    public int size() {
        return count;
    }

    // Display elements from top to bottom.
    public void display() {
        if (isEmpty()) {
            System.out.println("Stack is empty");
            return;
        }

        Node current = top;
        while (current != null) {
            System.out.print(current.data);
            if (current.next != null) {
                System.out.print(" -> ");
            }
            current = current.next;
        }
        System.out.println();
    }

    // Challenge 1: Reverse a string using this stack implementation.
    public static String reverseString(String str) {
        Stack charStack = new Stack();

        for (int i = 0; i < str.length(); i++) {
            charStack.push(str.charAt(i));
        }

        StringBuilder reversed = new StringBuilder();
        while (!charStack.isEmpty()) {
            reversed.append((char) charStack.pop());
        }
        return reversed.toString();
    }

    // Challenge 2: Check whether a string is a palindrome.
    public static boolean isPalindrome(String str) {
        Stack charStack = new Stack();

        for (int i = 0; i < str.length(); i++) {
            charStack.push(str.charAt(i));
        }

        StringBuilder reversed = new StringBuilder();
        while (!charStack.isEmpty()) {
            reversed.append((char) charStack.pop());
        }

        return str.equalsIgnoreCase(reversed.toString());
    }

    // Challenge 3: Reverse the stack using an auxiliary stack.
    public void reverseStack() {
        Stack auxiliaryStack = new Stack();

        while (!this.isEmpty()) {
            int value = this.pop();
            auxiliaryStack.push(value);
        }

        // Transfer ownership of the reversed linked list to this stack.
        this.top = auxiliaryStack.top;
        this.count = auxiliaryStack.count;

        // Prevent the temporary stack from retaining the same list.
        auxiliaryStack.top = null;
        auxiliaryStack.count = 0;
    }

    // Challenge 4: Find the middle element.
    // For an even number of elements, this returns the second middle
    // when counting from the top (e.g. 4 -> 3 -> 2 -> 1 returns 2).
    public int findMiddle() {
        if (isEmpty()) {
            System.out.println("Stack is empty");
            return -1;
        }

        Node slow = top;
        Node fast = top;

        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        return slow.data;
    }
}
