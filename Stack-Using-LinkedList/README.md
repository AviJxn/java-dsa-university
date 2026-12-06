# Stack Implementation Using Singly Linked List in Java

**Subject:** Data Structures and Algorithms  
**Topic:** Stack Implementation Using Linked List

## Description
This project implements a Stack using a manually created singly linked list.
It does not use Java's built-in `Stack` class or the Java Collection Framework.

## Files
- `Node.java` — node containing data and a reference to the next node.
- `Stack.java` — stack operations and additional challenges.
- `Main.java` — demonstration and test cases.

## Basic Operations
- `push(int data)`
- `pop()`
- `peek()`
- `isEmpty()`
- `size()`
- `display()`

## Additional Challenges
1. Reverse a string using the stack.
2. Check whether a string is a palindrome.
3. Reverse the stack using an auxiliary stack.
4. Find the middle element using slow and fast pointers.

## Compile and Run
```bash
javac Node.java Stack.java Main.java
java Main
```

## Complexity
| Operation | Time |
|---|---:|
| push | O(1) |
| pop | O(1) |
| peek | O(1) |
| isEmpty | O(1) |
| size | O(1) |
| display | O(n) |
| findMiddle | O(n) |
| reverseString | O(n) |
| isPalindrome | O(n) |
| reverseStack | O(n) |

The linked list uses O(n) space for n stack elements. The string and auxiliary-stack
challenges also require O(n) additional space.

## Note
`pop()` and `peek()` print an appropriate message and return `-1` when the stack is
empty. Since `-1` can also be a valid stack value, callers should check `isEmpty()`
before using these methods when that distinction matters.
