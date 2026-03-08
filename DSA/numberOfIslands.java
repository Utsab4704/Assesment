import java.util.*;

public class NumberOfIslands {

    public static void main(String[] args) {

        int[][] grid = {
                {1,1,0,0,0},
                {1,1,0,0,0},
                {0,0,1,0,0},
                {0,0,0,1,1}
        };

        int rows = grid.length;
        int cols = grid[0].length;
        int islands = 0;

        int[][] dirs = {{1,0},{-1,0},{0,1},{0,-1}};

        for(int i=0;i<rows;i++){
            for(int j=0;j<cols;j++){

                if(grid[i][j] == 1){
                    islands++;

                    Queue<int[]> q = new ArrayDeque<>();
                    q.add(new int[]{i,j});
                    grid[i][j] = 0;

                    while(!q.isEmpty()){
                        int[] cur = q.poll();

                        for(int[] d : dirs){
                            int x = cur[0] + d[0];
                            int y = cur[1] + d[1];

                            if(x>=0 && y>=0 && x<rows && y<cols && grid[x][y]==1){
                                q.add(new int[]{x,y});
                                grid[x][y] = 0;
                            }
                        }
                    }
                }
            }
        }

        System.out.println(islands);
    }
}