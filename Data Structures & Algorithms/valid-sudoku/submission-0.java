class Solution {
    public boolean isValidSudoku(char[][] board) {
        HashSet<String> seen = new HashSet<>();
        int n = board.length;
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                char val = board[i][j];

                if(val!='.'){
                    String row = "row" + i + val;
                    String col = "col" + j + val;
                    String box = "box" + (i/3) + (j/3) + val;

                    if(!seen.add(row) || !seen.add(col) || !seen.add(box)) return false;

                }
                
            }
        }
        return true;
    }
}
