class Solution {
    public boolean isValidSudoku(char[][] board) {
        HashSet<Character>[] row = new HashSet[9];
        HashSet<Character>[] col = new HashSet[9];
        HashSet<Character>[] box = new HashSet[9];
        for(int i=0; i<9; i++){
            row[i] = new HashSet<>();
        }
        for(int i=0; i<9; i++){
            col[i] = new HashSet<>();
        }
        for(int i=0; i<9; i++){
            box[i] = new HashSet<>();
        }
        for(int i =0; i<9; i++){
            for(int j=0; j<9; j++){
                char ele = board[i][j];
                if(ele != '.'){
                    int boxindex = (i/3)*3 + (j/3);
                    if(row[i].contains(ele) || col[j].contains(ele) ||                        box[boxindex].contains(ele)){
                        return false;
                    }
                    row[i].add(ele);
                    col[j].add(ele);
                    box[boxindex].add(ele);
                }
            }
        }
        return true;
    }
}
