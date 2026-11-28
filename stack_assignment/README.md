# Stack Implementation Using Singly Linked List (Java)

A Java implementation of the **Stack** data structure using a manually created **Singly Linked List**. This project is submitted as part of the Data Structures and Algorithms assignment.

## Student Details

| Field | Details |
|---|---|
| **Name** | Ravi Ranjan |
| **Class / Section** | AH |
| **Year** | 2nd Year |
| **Roll Number** | 46 |
| **Subject** | Data Structures and Algorithms |
| **Assignment Topic** | Stack Implementation Using Linked List |
| **Programming Language** | Java |

## About the Project

A stack follows the **LIFO (Last In, First Out)** principle. This means the element inserted most recently is the first element to be removed.

In this project, the stack is implemented from scratch using nodes. Each node stores an integer value and a reference to the next node. The `top` reference points to the first node in the linked list, which represents the top of the stack.

> **Implementation restriction:** Java's built-in `Stack` class and collection framework classes such as `ArrayList` and `LinkedList` are not used.

## Features

The project implements all the required stack operations:

| Method | Description | Time Complexity |
|---|---|---:|
| `push(int data)` | Inserts an element at the top of the stack. | O(1) |
| `pop()` | Removes and returns the top element. | O(1) |
| `peek()` | Returns the top element without removing it. | O(1) |
| `isEmpty()` | Checks whether the stack is empty. | O(1) |
| `size()` | Returns the number of elements in the stack. | O(1) |
| `display()` | Prints all elements from top to bottom. | O(n) |

### Additional Challenge Questions

All four challenges from the assignment are also implemented:

1. **Reverse a string:** Uses the custom stack to reverse the characters of a string.
2. **Palindrome check:** Checks whether a string reads the same forward and backward.
3. **Reverse a stack:** Transfers elements into another custom stack to reverse their order.
4. **Find the middle element:** Uses slow and fast pointers to find the middle node of the linked list.

## Project Structure

```text
Stack-Using-Linked-List-Java/
│
├── Node.java             # Defines a node (data and next reference)
├── Stack.java            # Implements stack operations using linked nodes
├── StackChallenges.java  # Contains the four additional challenge solutions
├── Main.java             # Runs examples and tests the implementation
└── README.md             # Project documentation
```

## Requirements

- Java Development Kit (JDK) installed
- A terminal or command prompt, or an IDE such as IntelliJ IDEA or VS Code

You can check your Java installation with:

```bash
java -version
javac -version
```

## How to Compile and Run

1. Download or clone this repository.
2. Open a terminal in the project folder.
3. Compile the Java source files:

   ```bash
   javac Node.java Stack.java StackChallenges.java Main.java
   ```

4. Run the program:

   ```bash
   java Main
   ```

## Testing

`Main.java` demonstrates the sample operations and includes additional checks for:

- Pushing and displaying multiple elements.
- Checking the top element using `peek()`.
- Removing elements using `pop()`.
- Checking the stack size and empty state.
- Calling `pop()`, `peek()`, and `display()` on an empty stack.
- Reversing a string and checking palindrome strings.
- Reversing a stack using another stack.
- Finding the middle element in odd-sized, even-sized, and empty stacks.

## Important Implementation Notes

- Calling `pop()` on an empty stack prints **`Stack Underflow`** and returns `null`.
- Calling `peek()` on an empty stack returns `null`.
- `findMiddle()` returns the second middle element (when counted from the top) if the stack contains an even number of elements.
- The palindrome check is exact and case-sensitive. Spaces and punctuation are treated as regular characters.
- `reverseStackUsingAnotherStack()` empties the original stack and returns a new stack containing the elements in reversed order.

## Learning Outcomes

Through this assignment, the implementation demonstrates:

- The LIFO principle of a stack.
- Linked-list node creation and reference handling.
- Insertion and deletion at the head of a singly linked list.
- Stack underflow handling and edge-case testing.
- Using a stack to solve basic string and data-structure problems.

---

**Submitted as an individual assignment.**
~`Ravi Ranjan`
~`Sec: AH, Roll: 46`
