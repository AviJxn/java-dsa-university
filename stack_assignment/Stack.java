/**
 * Stack implementation using a manually created singly linked list.
 * The top of the stack is represented by the head node.
 */
public class Stack {
    private Node top;
    private int count;

    /** Inserts an element at the top of the stack. */
    public void push(int data) {
        Node newNode = new Node(data);
        newNode.next = top;
        top = newNode;
        count++;
    }

    /**
     * Removes and returns the top element.
     * Prints "Stack Underflow" and returns null when the stack is empty.
     */
    public Integer pop() {
        if (isEmpty()) {
            System.out.println("Stack Underflow");
            return null;
        }

        int removedData = top.data;
        top = top.next;
        count--;
        return removedData;
    }

    /** Returns the top element without removing it, or null if empty. */
    public Integer peek() {
        return isEmpty() ? null : top.data;
    }

    /** Checks whether the stack contains no elements. */
    public boolean isEmpty() {
        return top == null;
    }

    /** Returns the number of elements currently in the stack. */
    public int size() {
        return count;
    }

    /** Displays elements from top to bottom. */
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

    /**
     * Returns the middle element using slow and fast pointers.
     * For an even number of elements, this returns the second middle
     * element when counted from the top. Returns null if the stack is empty.
     */
    public Integer findMiddle() {
        if (isEmpty()) {
            return null;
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
