package graph;

public class NumberOfIslands2 {
    /*
    * */
    public static int[] numOfIslandsII(int n, int m, int[][] q) {
        int[][] visited = new int[n][m];
        int[] parent = new int[(n*m)+1];
        int[] size = new int[(n*m)+1];

        for(int i=0; i< parent.length; i++){
            parent[i] = i;
            size[i] = 1;
        }

        int count =0;
        int[] ans = new int[q.length];
        int[] delRow = {-1,0,1,0};
        int[] delCol = {0,-1,0,1};
        int k = 0;


        for(int[] temp: q){
            int u = temp[0];
            int v = temp[1];
            if(visited[u][v] == 0){
                count++;
                for(int i=0; i<4; i++){
                    int r = u+delRow[i];
                    int c = v+delCol[i];
                    if(r>=0 && r<n && c>=0 && c<m && visited[r][c] == 1){
                        int upx = findPar(((u*m)+(v+1)), parent);
                        int upy = findPar(((r*m)+(c+1)), parent);
                        if(upx != upy) {
                            count--;
                            if (size[upx] > size[upy]) {
                                size[upx] += size[upy];
                                parent[upy] = upx;
                            } else {
                                size[upy] += size[upy];
                                parent[upy] = upy;
                            }
                        }
                    }
                }
                visited[u][v] = 1;
                ans[k] = count;
            }
            else{
                ans[k] = count;
            }
            k++;
        }
        return ans;

    }

    public static int findPar(int n, int[] arr){
        if(n==arr[n]) return n;
        arr[n] = findPar(arr[n],arr);
        return arr[n];
    }
}
