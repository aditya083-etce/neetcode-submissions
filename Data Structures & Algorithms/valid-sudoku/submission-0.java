class Solution {
    public boolean isValidSudoku(char[][] board) {
        Set<String> set = new HashSet();

        for (int row = 0; row < 9; row++) {
            for (int col = 0; col < 9; col++) {
                if (board[row][col] == '.') continue;

                String rowstring = String.valueOf(board[row][col]) + "_row_" + String.valueOf(row);
                String colstring = String.valueOf(board[row][col]) + "_col_" + String.valueOf(col);
                String boxstring = String.valueOf(board[row][col]) + "_boxrow_" + String.valueOf(row/3) + "_boxcol_" + String.valueOf(col/3);

                if (set.contains(rowstring) || set.contains(colstring) || set.contains(boxstring)) {
                    return false;
                }

                set.add(rowstring);
                set.add(colstring);
                set.add(boxstring);
            }
        }

        return true;
    }
}
