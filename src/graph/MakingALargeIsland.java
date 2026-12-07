package graph;

import java.util.HashSet;
import java.util.Set;

public class MakingALargeIsland {
    public static int largestIsland(int[][] grid) {
        int n = grid.length;
        int[] parent = new int[n*n];
        int[] size = new int[n*n];

        for(int i=0; i<n*n; i++){
            parent[i] = i;
            size[i] = 1;
        }

        int[] delRow = {-1,0,1,0};
        int[] delCol = {0,-1,0,1};


        for(int i=0; i<n; i++){
            for(int j=0; j<n; j++){
                if(grid[i][j] == 0) continue;
                for(int k=0; k<4; k++){
                    int row = i+delRow[k];
                    int col = j+delCol[k];
                    if(row>=0 && row<n && col>=0 && col<n && grid[row][col] == 1 && findPar((i*n)+j, parent) != findPar((row*n)+col, parent)){
                        unionBySize(parent, size, (i*n)+j , (row*n)+col);
                    }
                }
            }
        }

        int ans = 0;
        boolean isZero = false;

        for(int i=0; i<n; i++){
            for(int j=0; j<n; j++){
                Set<Integer> set = new HashSet<>();
                if(grid[i][j] == 0) {
                    isZero = true;
                    for(int k=0; k<4; k++){
                        int row = i+delRow[k];
                        int col = j+delCol[k];
                        if(row>=0 && row<n && col>=0 && col<n && grid[row][col] == 1){
                            set.add(findPar((row*n)+col, parent));
                        }
                    }
                    int temp = 0;
                    for(int ele: set){
                        temp += size[ele];
                    }
                    ans = Math.max(temp+1, ans);
                }

            }
        }

        if(!isZero) return n*n;

        return ans;
    }

    public static void unionBySize(int[] parent, int[] size, int u, int v){
        int upu = findPar(u, parent);
        int upv = findPar(v, parent);

        if(size[upu] > size[upv]){
            size[upu] += size[upv];
            parent[upv] = upu;
        }else{
            size[upv] += size[upu];
            parent[upu] = upv;
        }
    }


    public static int findPar(int n, int[] arr){
        if(n==arr[n]) return n;
        arr[n] = findPar(arr[n], arr);
        return arr[n];
    }

}
