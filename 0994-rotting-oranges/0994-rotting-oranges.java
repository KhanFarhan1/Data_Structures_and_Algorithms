// class Solution {
//     static int[] r = {0 , 0 , -1 , 1};
//     static int[] c = {-1 , 1 , 0 , 0};
    // public boolean isValid_Postion(int row ,int col,int[][] grid){
    //     if(row < 0 || col < 0 || row >= grid.length || col >= grid[0].length){
    //         return false;
    //     }
    //     return true;
    // }
//     public void dfs(int[][] grid , boolean [][] isVisted , int row , int col){
//         isVisted[row][col] = true;
//         for(int i = 0 ; i <4 ; i++){
//             int curr_row = r[i] + row;
//             int curr_col = c[i] + col;
//             if(isValid_Postion(curr_row , curr_col , grid) && grid[curr_row][curr_col] == 1){
//                 grid[curr_row][curr_col] = 2;
//             }
//         }

//     }
//     public int orangesRotting(int[][] grid) {
//         int ans = 0;
//         boolean [][] isVisted = new boolean[grid.length][grid[0].length];
//         for(int i = 0 ; i<grid.length ; i++){
//             for(int j = 0 ; j<grid[0].length ; j++){
//                 if(grid[i][j] == 2 && isVisted[i][j] == false){
//                     //function call
//                     dfs(grid , isVisted , i , j);
//                     ans++;
//                 }
//             }
//         }
//         for(int i = 0 ; i<grid.length ; i++){
//             for(int j = 0 ; j<grid[0].length ; j++){
//                 if(grid[i][j] == 1){
//                     return -1;
//                 }
//             }
//         }
//         return ans;
//     }
// }
class Solution {
    class co_ordinate{
        int row ; 
        int col ;
        co_ordinate(int r , int c){
            this.row = r;
            this.col = c;
        }
    }
    static int [] r = {0 , 0 , -1 , 1};
    static int [] col = {-1 , 1 , 0 , 0};
    public boolean isValid(int row ,int col,int[][] grid){
    if(row < 0 || col < 0 || row >= grid.length || col >= grid[0].length){
        return false;
    }
        return true;
    }
    public int bfs(int[][] grid , int fresh_oranges , Queue<co_ordinate> q ){
        int time = 0;
        while(!q.isEmpty() && fresh_oranges > 0){
            int size = q.size();
            time++;
            while(size > 0){
                co_ordinate c = q.remove();
                for(int i = 0 ; i<4 ; i++){
                    int curr_r = c.row + r[i];
                    int curr_c = c.col + col[i];
                    if(isValid(curr_r , curr_c , grid) && grid[curr_r][curr_c] == 1){
                        q.add(new co_ordinate(curr_r , curr_c));
                        grid[curr_r][curr_c] = -1;
                        fresh_oranges--;
                    }
                } 
                size--;
            }
        }
        if(fresh_oranges > 0){
            return -1;
        }
        return time;
    }
    public int orangesRotting(int[][] grid) {
        int fresh_oranges = 0; 
        Queue<co_ordinate> q = new LinkedList<>();
        for(int i = 0 ; i< grid.length ; i++){
            for(int j = 0 ; j<grid[0].length ; j++){
                if(grid[i][j] == 1){
                    fresh_oranges++;
                }
                if(grid[i][j] == 2){
                    q.add(new co_ordinate(i , j));
                    grid[i][j] = -1;
                }
            }
        }
        return bfs(grid , fresh_oranges , q);
    }
}