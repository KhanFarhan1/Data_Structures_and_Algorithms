/*Number of Islands – DFS Boundary & Direction Mistakes**

1. Array indexing starts from `0`, so valid indexes are `0` to `length - 1`; use `>= length` for boundary checking.
2. Never modify the original `row` and `col` inside the direction loop; use temporary variables (`n_row`, `n_col`).
3. Never put `return` inside the direction loop, otherwise DFS checks only the first direction.
4. Pass current cell coordinates (`i`, `j`) to DFS, not total grid dimensions (`row`, `col`).*/
class Solution {
    static int[] r = {0,0,-1,1};
    static int[] c = {-1,1,0,0};
    public boolean isvalid(int row,int col,char[][] grid){
        if(row < 0 || row >= grid.length || col < 0 || col >= grid[0].length){
            return false;
        }
        return true;
    }
    public void dfs(char[][] grid , boolean [][] matrix , int row , int col ){
        matrix[row][col] = true;
        for(int i = 0 ; i< 4 ; i++){
            int n_row = row+r[i];
            int n_col = col+c[i];
            if(isvalid(n_row , n_col , grid) && grid[n_row][n_col] == '1' && matrix[n_row][n_col] == false){
                dfs(grid , matrix , n_row , n_col);
            }
        }
        return;
    }
    public int numIslands(char[][] grid) {
        int row = grid.length;
        int col = grid[0].length;
        int ans = 0;
        boolean [][] matrix = new boolean[row][col];
        for(int i = 0 ; i<row ; i++){
            for(int j = 0 ; j<col ; j++){
                if(grid[i][j] == '1' && matrix[i][j] == false){
                    dfs(grid , matrix , i , j);
                    ans++;
                }
            }
        }
        return ans;
    }
}