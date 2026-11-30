// Design an algorithm to encode a list of strings to a string. The encoded string is then sent over the network and is decoded back to the original list of strings.

// Machine 1 (sender) has the function:

// String encode(List<String> strs) {
//     // ... your code
//     return encoded_string;
// }
// Machine 2 (receiver) has the function:

// List<String> decode(String encoded_string) {
//     // ... your code
//     return decoded_strs;
// }
// So Machine 1 does:

// String encoded_string = encode(strs);
// and Machine 2 does:

// List<String> decoded_strs = decode(encoded_string);

// decoded_strs in Machine 2 should be the same as the input strs in Machine 1.

// Implement the encode and decode methods.

// Example 1:

// Input: strs = ["Hello","World"]

// Output: ["Hello","World"]
// Explanation:

// Solution solution = new Solution();
// String encoded_string = solution.encode(strs);

// // Machine 1 ---encoded_string---> Machine 2

// List<String> decoded_strs = solution.decode(encoded_string);

// Example 2:

// Input: strs = [""]

// Output: [""]

// Constraints:

// 0 <= strs.length < 100
// 0 <= strs[i].length < 200
// strs[i] contains any possible characters out of 256 valid ASCII characters.

class Solution {

    public String encode(List<String> strs) {
       StringBuilder sb = new StringBuilder(); //create an empty stringbuilder
       for(String s : strs){ //fetch the strings one by one from the list to make it a single string using sb
        sb.append(s.length()); // we use the length of the string in order to extract the reqd string alone from the whole string during decoding
        sb.append('#'); // this is the seperator at which the j stops and understands that there is a string up ahead and we need to extract it
        sb.append(s);// whole string appended finally
       }
       String s = sb.toString();//conversion from sb to string
       return s;
    }

    public List<String> decode(String str) {
        List<String> sl = new ArrayList<>();//store the strings
        int i = 0;//initially i is 0
        while(i<str.length()){ //go until the end of the whole string 
            int j = i;//j must start exactly from where i is
            while(str.charAt(j)!='#'){ // j must move until it sees #
                j++;
            }
            int len = Integer.parseInt(str.substring(i,j));//if hash seen, then the previous value will be our length integer, so parseint(convert to int) by extracting just that value
            String s = str.substring(j+1,j+1+len);// now the rest of the string starting from next letter to #, until the length of the string, we extract that and that is our substring
            sl.add(s);

            i = j + 1 + len;//start exactly from the end of the first string in the main string
        }
        return sl;
    }
      
}

