/** Solutions to the additional stack challenges in the assignment. */
public class StackChallenges {
    private StackChallenges() {
        // Utility class; do not create objects of this class.
    }

    /** Reverses a string by pushing its characters onto the custom stack. */
    public static String reverseString(String input) {
        if (input == null) {
            return null;
        }

        Stack characterStack = new Stack();
        for (int i = 0; i < input.length(); i++) {
            characterStack.push(input.charAt(i));
        }

        StringBuilder reversed = new StringBuilder();
        while (!characterStack.isEmpty()) {
            reversed.append((char) characterStack.pop().intValue());
        }
        return reversed.toString();
    }

    /**
     * Checks an exact, case-sensitive palindrome.
     * Spaces and punctuation are treated as ordinary characters.
     */
    public static boolean isPalindrome(String input) {
        if (input == null) {
            return false;
        }

        Stack characterStack = new Stack();
        for (int i = 0; i < input.length(); i++) {
            characterStack.push(input.charAt(i));
        }

        for (int i = 0; i < input.length(); i++) {
            Integer value = characterStack.pop();
            if (value == null || input.charAt(i) != (char) value.intValue()) {
                return false;
            }
        }
        return true;
    }

    /**
     * Reverses a stack by transferring its elements to another stack.
     * The original stack is emptied; the returned stack contains the
     * elements in reverse order.
     */
    public static Stack reverseStackUsingAnotherStack(Stack original) {
        if (original == null) {
            throw new IllegalArgumentException("Stack must not be null");
        }

        Stack reversed = new Stack();
        while (!original.isEmpty()) {
            Integer value = original.pop();
            if (value != null) {
                reversed.push(value);
            }
        }
        return reversed;
    }
}
