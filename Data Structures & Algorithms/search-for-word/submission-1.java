class Solution {
    public boolean exist(char[][] board, String word) {
        int m = board.length;
        int n = board[0].length;

        StringBuilder sb = new StringBuilder();
        boolean [][] visited = new boolean[m][n];

        for(int i = 0; i < m; i++){
            for(int j = 0; j < n; j++){
                if(board[i][j] == word.charAt(0) && checkWord(board, i, j, visited, word, 0, sb)){
                    return true;
                }
            }
        }
    return false;
    }

    public boolean checkWord(char [][] board, int i, int j, boolean [][] visited, String word, int idx, StringBuilder sb){
        if(idx == word.length()){
            if(sb.toString().equals(word)){
                return true;
            }
        return false;
        }

        if(i < 0 || j < 0 || i >= board.length || j >= board[0].length || visited[i][j] || board[i][j] != word.charAt(idx)){
            return false;
        }

        visited[i][j] = true;
        sb.append(board[i][j]);
        boolean found = checkWord(board, i - 1, j, visited, word, idx + 1, sb) 
                        || checkWord(board, i + 1, j, visited, word, idx + 1, sb)
                        || checkWord(board, i, j - 1, visited, word, idx + 1, sb)
                        || checkWord(board, i, j + 1, visited, word, idx + 1, sb);

        sb.setLength(sb.length() - 1);
        visited[i][j] = false;

    return found;
    }
}
