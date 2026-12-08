// You are given a string s consisting of the following characters: '(', ')', '{', '}', '[' and ']'.

// The input string s is valid if and only if:

// Every open bracket is closed by the same type of close bracket.
// Open brackets are closed in the correct order.
// Every close bracket has a corresponding open bracket of the same type.
// Return true if s is a valid string, and false otherwise.

// Example 1:

// Input: s = "[]"

// Output: true
// Example 2:

// Input: s = "([{}])"

// Output: true
// Example 3:

// Input: s = "[(])"

// Output: false

// Explanation: The brackets are not closed in the correct order.

// Constraints:

// 1 <= s.length <= 1000

class Solution {
    public boolean isValid(String s) {
        Stack<Character> st = new Stack<>();
        Map<Character,Character> map = new HashMap<>(); //creating a map in order to store the key as the closing bracket and the value as opening bracket
        map.put(')','(');
        map.put(']','[');
        map.put('}','{');
        for(int i = 0; i<s.length(); i++){
            char ch = s.charAt(i);
            if(map.containsKey(ch)){ //we can check whether the ch is a closing bracket by checking whether its one of the keys
                if(st.isEmpty() || st.peek()!=map.get(ch)){ // we also verify whether the stack is empty when we arrive at a closing bracket, since only an opening bracket could be pushed in, since a valid paranthesis will never start with a closing bracket, also we need to verify whether the topmost value is not the opening bracket to the current closing paranthesis, if not, then we need to return false
                    return false;
                }
                st.pop();// if the topmost stack element is a opening bracket corresponding to the closing bracket in ch, then we need to pop the topmost element out from the stack
            }else{
                st.push(ch); // if the ch is a opening bracket then we need to push it into the stack
            }
        }
        return st.isEmpty(); // will return true, if stack is empty
    }
}
