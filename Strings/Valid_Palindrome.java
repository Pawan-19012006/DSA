// Given a string s, return true if it is a palindrome, otherwise return false.

// A palindrome is a string that reads the same forward and backward. It is also case-insensitive and ignores all non-alphanumeric characters.

// Note: Alphanumeric characters consist of letters (A-Z, a-z) and numbers (0-9).

// Example 1:

// Input: s = "Was it a car or a cat I saw?"

// Output: true
// Explanation: After considering only alphanumerical characters we have "wasitacaroracatisaw", which is a palindrome.

// Example 2:

// Input: s = "tab a cat"

// Output: false
// Explanation: "tabacat" is not a palindrome.

// Constraints:

// 1 <= s.length <= 1000
// s is made up of only printable ASCII characters.

class Solution {
    public boolean isPalindrome(String s) {
        StringBuilder sbf = new StringBuilder();
        for(int i = 0; i<s.length(); i++){
            if(Character.isLetterOrDigit(s.charAt(i))){ 
                sbf.append(Character.toLowerCase(s.charAt(i))); //ex: "Was it a car or a cat I saw?" converted to "wasitacaroracatisaw", taken only the alphanumeric characters and then converted them to lowercase, so that it could be easy when we are checking whether two strings are equal
            }
        }
        StringBuilder sbb = new StringBuilder();
        for(int i = s.length()-1; i>=0; i--){
            if(Character.isLetterOrDigit(s.charAt(i))){
                sbb.append(Character.toLowerCase(s.charAt(i)));
            }
        }

        String s1 = sbf.toString();
        String s2 = sbb.toString();
        if(s1.equals(s2)){
            return true;
        }else{
            return false;
        }

    }
}
