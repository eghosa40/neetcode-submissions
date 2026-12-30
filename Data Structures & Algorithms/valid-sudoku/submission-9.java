class Solution {
    public boolean isValidSudoku(char[][] board) {
        for(int c = 0; c < board.length; c++){
            Set<Character> col = new HashSet<>();
            for(int r = 0; r < board[0].length; r++){
                if(board[r][c] == '.') continue;
                if(col.contains(board[r][c])) return false; else col.add(board[r][c]);
            }
        }

        for(int r = 0; r < board.length; r++){
            Set<Character> row = new HashSet<>();
            for(int c = 0; c < board[0].length; c++){
                if(board[r][c] == '.') continue;
                if(row.contains(board[r][c])) return false; else row.add(board[r][c]);
            }
        }

        for(int b = 0; b < 9; b++){
            Set<Character> box = new HashSet<>();

            for(int i = 0; i < 3; i++){
                for(int j = 0; j < 3; j++){
                    int r = (b / 3) * 3 + i;
                    int c = (b % 3) * 3 + j;

                    if(board[r][c] == '.') continue;
                    if(box.contains(board[r][c])) return false; else box.add(board[r][c]);
                }
            }
        }

        return true;
    }
}
