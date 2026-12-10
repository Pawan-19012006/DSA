// Implement a last-in-first-out (LIFO) stack using only two queues. The implemented stack should support all the functions of a normal stack (push, top, pop, and empty).

// Implement the MyStack class:

// void push(int x) Pushes element x to the top of the stack.
// int pop() Removes the element on the top of the stack and returns it.
// int top() Returns the element on the top of the stack.
// boolean empty() Returns true if the stack is empty, false otherwise.
// Notes:

// You must use only standard operations of a queue, which means that only push to back, peek/pop from front, size and is empty operations are valid.
// Depending on your language, the queue may not be supported natively. You may simulate a queue using a list or deque (double-ended queue) as long as you use only a queue's standard operations.
 
// Example 1:

// Input
// ["MyStack", "push", "push", "top", "pop", "empty"]
// [[], [1], [2], [], [], []]
// Output
// [null, null, null, 2, 2, false]

// Explanation
// MyStack myStack = new MyStack();
// myStack.push(1);
// myStack.push(2);
// myStack.top(); // return 2
// myStack.pop(); // return 2
// myStack.empty(); // return False
 
// Constraints:

// 1 <= x <= 9
// At most 100 calls will be made to push, pop, top, and empty.
// All the calls to pop and top are valid.

// Follow-up: Can you implement the stack using only one queue?

class MyStack {

    Queue<Integer> q1;
    Queue<Integer> q2;

    public MyStack() {
        q1 = new LinkedList<>();
        q2 = new LinkedList<>();
    }
    
    public void push(int x) {
        q1.offer(x);
    }
    
    public int pop() {
        while(q1.size() > 1){ // we need to poll all the elements from q1, until we reach the last element, which will be our topmost element in case of stack
            q2.offer(q1.poll()); //storing all the elements in q2
        }
        int val = q1.poll(); // val is our element to be polled and returned, we store it in val, since we dont want its value to be lost
        q1 = q2;// before returning, we again need to put all the elements back into q1
        q2 = new LinkedList<>(); // we need to refresh q2 for the next push
        return val; // returning the value
    }
    
    public int top() {
        while(q1.size() > 1){ // same stuff for peek
            q2.offer(q1.poll()); 
        }
        int val = q1.peek();
        q2.offer(val);// but since we arent removing the element completely we need to add that element also into q2
        q1 = q2;//then again follow same steps
        q2 = new LinkedList<>();
        return val;
    }
    
    public boolean empty() {
        return q1.isEmpty();// only if q1 is empty we say its empty
    }
}

/**
 * Your MyStack object will be instantiated and called as such:
 * MyStack obj = new MyStack();
 * obj.push(x);
 * int param_2 = obj.pop();
 * int param_3 = obj.top();
 * boolean param_4 = obj.empty();
 */