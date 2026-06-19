class Solution {
    public void islandsAndTreasure(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;
        int land = 2147483647;
        Queue<int[]> q = new LinkedList<>();
        for(int i = 0;i<n;i++){
            for(int j = 0;j<m;j++){
                if(grid[i][j]==0){
                   q.add(new int[]{i,j,0});
                }
            }
        }
        int[] xdel = {1,0,-1,0};
        int[] ydel = {0,1,0,-1};
        while(q.size() > 0){
            int[] cell = q.poll();
            int x = cell[0];
            int y = cell[1];
            int dist = cell[2];
            for(int i =0;i<4;i++){
                int xNew = x+xdel[i];
                int yNew = y+ydel[i];
                if(xNew >= 0 && xNew < n && yNew >= 0 && yNew < m && grid[xNew][yNew] == land){
                    grid[xNew][yNew] = dist+1;
                    q.add(new int[]{xNew,yNew,dist+1});
                }
            }
        }
    }
}
