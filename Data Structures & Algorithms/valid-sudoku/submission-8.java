class Solution {
    public boolean isValidSudoku(char[][] board) {
        
        // Same number cant appear in the same line
        // Same number cant appear in the same column
        // Same number cant appear on a board 3x3

        // Validate Line
        for(int i = 0; i < board.length; i++) {
            if(!validRow(board[i])) return false;
        }

        // Validate Col
        for(int i = 0; i < board.length; i++) {
            if(!validCol(board, i)) return false;
        }

        // validate board 3x3
        for(int i = 0; i < 9; i+=3) {
            for(int j = 0; j < 9; j+=3) {
                if(!valid3By3Grid(board, i, j)) return false;
            }
        }

        return true;
    }

    private boolean validRow(char[] row) {
        Set<Integer> set = new HashSet<Integer>();
        int emptyCount = 0;
        for(int i = 0; i < row.length; i++) {
            if(set.contains(Character.getNumericValue(row[i]))) return false;
            else {
                if(row[i] != '.') set.add(Character.getNumericValue(row[i]));
            }
        }
        return true;
    }

    private boolean validCol(char[][] board, int col) {
        Set<Integer> set = new HashSet<Integer>();
        int emptyCount = 0;
        for(int i = 0; i < board.length; i++) {
            if(board[i][col] != '.') set.add(Character.getNumericValue(board[i][col]));
            else emptyCount++;
        }
        if(set.size() + emptyCount != board.length) return false;
        return true;
    }

    private boolean valid3By3Grid(char[][] board, int startRow, int startCol) {
        Set<Integer> set = new HashSet<Integer>();
        int emptyCount = 0;

        for(int i = startRow; i < startRow + 3; i++) {
            for(int j = startCol; j < startCol + 3; j++) {
                if(board[i][j] != '.') set.add(Character.getNumericValue(board[i][j]));
                else emptyCount++;
            }
        }

        if(set.size() + emptyCount != board.length) return false;
        return true; 
    }

}
