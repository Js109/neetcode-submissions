class Solution {
    public boolean isValidSudoku(char[][] board) {
    if (board == null || board.length != 9) {
        return false;
    }

    for (int row = 0; row < 9; row++) {
        if (board[row] == null || board[row].length != 9) {
            return false;
        }
    }

    // Check rows
    for (int row = 0; row < 9; row++) {
        Set<Character> seen = new HashSet<>();

        for (int column = 0; column < 9; column++) {
            char value = board[row][column];

            if (value == '.') continue;
            if (value < '1' || value > '9' || !seen.add(value)) {
                return false;
            }
        }
    }

    // Check columns
    for (int column = 0; column < 9; column++) {
        Set<Character> seen = new HashSet<>();

        for (int row = 0; row < 9; row++) {
            char value = board[row][column];

            if (value == '.') continue;
            if (value < '1' || value > '9' || !seen.add(value)) {
                return false;
            }
        }
    }

    // Check 3 x 3 sub-boxes
    for (int boxRow = 0; boxRow < 9; boxRow += 3) {
        for (int boxColumn = 0; boxColumn < 9; boxColumn += 3) {
            Set<Character> seen = new HashSet<>();

        for (int rowOffset = 0; rowOffset < 3; rowOffset++) {
            for (int columnOffset = 0; columnOffset < 3; columnOffset++) {
                char value = board[boxRow + rowOffset][boxColumn + columnOffset];

                    if (value != '.' && !seen.add(value)) {
                        return false;
                    }
                }
            }
        }
    }

    return true;
    }
}
