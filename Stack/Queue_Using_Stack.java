// Implement a first in first out (FIFO) queue using only two stacks. The implemented queue should support all the functions of a normal queue (push, peek, pop, and empty).

// Implement the MyQueue class:

// void push(int x) Pushes element x to the back of the queue.
// int pop() Removes the element from the front of the queue and returns it.
// int peek() Returns the element at the front of the queue.
// boolean empty() Returns true if the queue is empty, false otherwise.
// Notes:

// You must use only standard operations of a stack, which means only push to top, peek/pop from top, size, and is empty operations are valid.
// Depending on your language, the stack may not be supported natively. You may simulate a stack using a list or deque (double-ended queue) as long as you use only a stack's standard operations.

// Example 1:

// Input
// ["MyQueue", "push", "push", "peek", "pop", "empty"]
// [[], [1], [2], [], [], []]
// Output
// [null, null, null, 1, 1, false]

// Explanation
// MyQueue myQueue = new MyQueue();
// myQueue.push(1); // queue is: [1]
// myQueue.push(2); // queue is: [1, 2] (leftmost is front of the queue)
// myQueue.peek(); // return 1
// myQueue.pop(); // return 1, queue is [2]
// myQueue.empty(); // return false
 

// Constraints:

// 1 <= x <= 9
// At most 100 calls will be made to push, pop, peek, and empty.
// All the calls to pop and peek are valid.

class MyQueue {

    Stack<Integer> st1;//stack 1 is the main stack where elements be pushed into
    Stack<Integer> st2;// stack 2 is a temp store for the elements, whenever a pop or peek operation occurs, we use it to store and pop/peek the elements from it

    public MyQueue() {
        st1 = new Stack<>();
        st2 = new Stack<>();
    }
    
    public void push(int x) {
        st1.push(x); //initial push of all the elements
    }
    
    public int pop() {
        if(st2.isEmpty()){ // if the stack 2 is empty, and we have a pop operation, we would need to take the elements from the stack 1 and push it into stack 1
            while(!st1.isEmpty()){ // we need to have elements in stack 1 to pop and push in stack 2
                st2.push(st1.pop()); // now we can just pop the elements from stack 1, push it to stack 2
            }
        }
        return st2.pop(); // directly pop the topmost element from the stack 2, if stack 2 is not empty in the next pop operation, directly the topmost element will be popped in that operation from stack 2 without disturbing stack 1
    }
    
    public int peek() { //same stuff as pop, just change to peek
        if(st2.isEmpty()){
            while(!st1.isEmpty()){
                st2.push(st1.pop());
            }
        }
        return st2.peek();
    }
    
    public boolean empty() {
        return st1.isEmpty() && st2.isEmpty();// we need to check both the stacks whether its empty since stack 1 could be completely empty but stack 2 can contain all the elements of stack 1, so that wont be valid
    }
}