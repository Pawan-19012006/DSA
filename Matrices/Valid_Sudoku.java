// You are given a 9 x 9 Sudoku board board. A Sudoku board is valid if the following rules are followed:

// Each row must contain the digits 1-9 without duplicates.
// Each column must contain the digits 1-9 without duplicates.
// Each of the nine 3 x 3 sub-boxes of the grid must contain the digits 1-9 without duplicates.
// Return true if the Sudoku board is valid, otherwise return false

// Note: A board does not need to be full or be solvable to be valid.

// Input: board =
// [["1","2",".",".","3",".",".",".","."],
//  ["4",".",".","5",".",".",".",".","."],
//  [".","9","8",".",".",".",".",".","3"],
//  ["5",".",".",".","6",".",".",".","4"],
//  [".",".",".","8",".","3",".",".","5"],
//  ["7",".",".",".","2",".",".",".","6"],
//  [".",".",".",".",".",".","2",".","."],
//  [".",".",".","4","1","9",".",".","8"],
//  [".",".",".",".","8",".",".","7","9"]]

// Output: true
// Example 2:

// Input: board =
// [["1","2",".",".","3",".",".",".","."],
//  ["4",".",".","5",".",".",".",".","."],
//  [".","9","1",".",".",".",".",".","3"],
//  ["5",".",".",".","6",".",".",".","4"],
//  [".",".",".","8",".","3",".",".","5"],
//  ["7",".",".",".","2",".",".",".","6"],
//  [".",".",".",".",".",".","2",".","."],
//  [".",".",".","4","1","9",".",".","8"],
//  [".",".",".",".","8",".",".","7","9"]]

// Output: false
// Explanation: There are two 1's in the top-left 3x3 sub-box.

// Constraints:

// board.length == 9
// board[i].length == 9
// board[i][j] is a digit 1-9 or '.'.

class Solution {
    public boolean isValidSudoku(char[][] board) {
        //row validation
        for(int i = 0; i<board.length; i++){
            HashSet<Character> set = new HashSet<>();//using a hashset to store the values and check for duplicates
            for(int j = 0; j<board[0].length; j++){
                if(board[i][j]=='.'){
                    continue;
                }
                if(set.contains(board[i][j])){
                    return false;
                }
                set.add(board[i][j]);
            }
        }

        //column validation
        for(int c = 0; c<board[0].length; c++){
            HashSet<Character> set = new HashSet<>();
            for(int r = 0; r<board.length; r++){
                if(board[r][c]=='.'){
                    continue;
                }
                if(set.contains(board[r][c])){
                    return false;
                }
                set.add(board[r][c]);
            }
        }

        //3x3 boxes validation
        for(int i = 0; i<9; i+=3){//outer loop will be responsible for traversing from 3x3 boxes to boxes
            for(int j = 0; j<9; j+=3){
                HashSet<Character> set = new HashSet<>();
                for(int r = i; r<i+3; r++){//inner loop will be responsible for traversing through each element, in each row, inside the 3x3 boxes
                    for(int c = j; c<j+3; c++){
                        if(board[r][c]=='.'){
                            continue;
                        }
                        if(set.contains(board[r][c])){
                            return false;
                        }
                        set.add(board[r][c]);
                    }
                }
            }
        }

        return true;
        
    }
}
