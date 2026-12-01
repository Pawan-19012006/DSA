// Given an integer array nums, return an array output where output[i] is the product of all the elements of nums except nums[i].

// Each product is guaranteed to fit in a 32-bit integer.

// Follow-up: Could you solve it in 
// O
// (
// n
// )
// O(n) time without using the division operation?

// Example 1:

// Input: nums = [1,2,4,6]

// Output: [48,24,12,8]
// Example 2:
s
// Input: nums = [-1,0,1,2,3]

// Output: [0,-6,0,0,0]
// Constraints:

// 2 <= nums.length <= 100,000
// -30 <= nums[i] <= 30
// The product of any prefix or suffix of nums is guaranteed to fit in a 32-bit integer.

class Solution {
    public int[] productExceptSelf(int[] nums) {
        int[] leftproduct = new int[nums.length]; //creating an empty array to store the left to right product
        int[] rightproduct = new int[nums.length]; // creating an empty array to store the right to left products
        leftproduct[0] = 1;//initially our first val of array will be 1, since there is no element towards its left, therefore, we keep it as 1
        rightproduct[nums.length-1] = 1;//similarly on the right end there are no elements, therefore, we keep it as 1
        for(int i = 1; i<nums.length; i++){ //now the leftproduct will start from the second element of array
            leftproduct[i] = nums[i-1] * leftproduct[i-1]; // value will be the nums[i-1] * leftproduct[i-1], ex, using an array of [1,2,4,6], if we have lp=[1] for now, the second element, nums[i-1] = 1, lp[i-1] = 1, 1 * 1, second element becomes 1, likewise continue for all the other elements  
        }
        for(int i = nums.length-2; i>=0; i--){ //now the rightproduct array will start from the last before element, which is lp[i-2], since we already have lp[i-1]
            rightproduct[i] = nums[i+1] * rightproduct[i+1];//similar to left to right, we need to start from last, calculate nums[i+1] = nums[3] = 6, rightproduct[i+1] = 1, therefore, lp[i] = 6 * 1 = 6
        }
        int[] product = new int[nums.length];
        for(int i = 0; i<nums.length; i++){
            product[i] = leftproduct[i] * rightproduct[i];//now finally we need the final array, which will contain the product of leftproduct and rightproduct on the two sides of the every element, ex, in [1,2,4,6], value of 2 will be lp=1, rp = 4*6=24, therefore 24*1 = 24 
        }
        return product;
    }
}  

