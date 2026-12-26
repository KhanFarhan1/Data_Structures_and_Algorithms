class Solution {
    static int r[] = {-1,1,0,0};
    static int col[] = {0,0,-1,1};
    class co_ordinate{
        int row;
        int col;
        co_ordinate(int r , int c){
            this.row = r;
            this.col = c;
        }
    }
    public boolean isValid(int[][] image , int i , int j ){
        if(i<0 || i>=image.length || j<0 || j>=image[0].length){
            return false;
        }
        return true;
    }
    public void bfs(int[][] image, Queue<co_ordinate> q ,int sr, int sc, int color , int target){
        while(!q.isEmpty()){
            co_ordinate c = q.remove();
            if(image[c.row][c.col] != color){
                image[c.row][c.col] = color;
                for(int i = 0 ; i<4;i++){
                    int new_r = c.row + r[i];
                    int new_c = c.col + col[i];
                    if(isValid(image , new_r , new_c) && image[new_r][new_c] == target){
                        q.add(new co_ordinate(new_r , new_c));
                    }
                }
            }
        }
    }
    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
        if(image[sr][sc] == color){
            return image;
        }
        Queue<co_ordinate> q = new LinkedList<>();
        int target = image[sr][sc];
        q.add(new co_ordinate(sr , sc));
        bfs(image ,q, sr ,sc , color , target);
        return image;
    }
}