package graph;

import java.util.HashMap;
import java.util.Map;

public class MostStonesRemovedWithSameRowOrColumn {

    /*
    * On a 2D plane, we place n stones at some integer coordinate points. Each coordinate point may have at most one stone.
        A stone can be removed if it shares either the same row or the same column as another stone that has not been removed.
        Given an array stones of length n where stones[i] = [xi, yi] represents the location of the ith stone, return the largest possible number of stones that can be removed.

        Example 1:
        Input: stones = [[0,0],[0,1],[1,0],[1,2],[2,1],[2,2]]
        Output: 5
        Explanation: One way to remove 5 stones is as follows:
        1. Remove stone [2,2] because it shares the same row as [2,1].
        2. Remove stone [2,1] because it shares the same column as [0,1].
        3. Remove stone [1,2] because it shares the same row as [1,0].
        4. Remove stone [1,0] because it shares the same column as [0,0].
        5. Remove stone [0,1] because it shares the same row as [0,0].
        Stone [0,0] cannot be removed since it does not share a row/column with another stone still on the plane.
        Example 2:

        Input: stones = [[0,0],[0,2],[1,1],[2,0],[2,2]]
        Output: 3
        Explanation: One way to make 3 moves is as follows:
        1. Remove stone [2,2] because it shares the same row as [2,0].
        2. Remove stone [2,0] because it shares the same column as [0,0].
        3. Remove stone [0,2] because it shares the same row as [0,0].
        Stones [0,0] and [1,1] cannot be removed since they do not share a row/column with another stone still on the plane.
        Example 3:

        Input: stones = [[0,0]]
        Output: 0
        Explanation: [0,0] is the only stone on the plane, so you cannot remove it.


        Constraints:

        1 <= stones.length <= 1000
        0 <= xi, yi <= 104
        No two stones are at the same coordinate point.
        */

    public static int removeStones(int[][] stones) {
        int m = 0;
        int n = 0;

        for(int[] arr: stones){
            m = Math.max(m, arr[0]);
            n = Math.max(n, arr[1]);
        }

        int[] parent = new int[m+n+2];
        int[] size = new int[m+n+2];

        for(int i=0; i<parent.length; i++){
            parent[i] = i;
            size[i] = 1;
        }

        Map<Integer, Integer> map = new HashMap<>();
        for(int[] arr: stones){
            int row = arr[0];
            int col = arr[1]+m+1;
            unionBySize(parent, size, row, col);
            map.put(row, 1);
            map.put(col,1);
        }

        int count = 0;

        for(Map.Entry<Integer, Integer> entry: map.entrySet()){
            if(findPar(entry.getKey(), parent) == entry.getKey()){
                count++;
            }
        }

        return stones.length - count;


    }

    public static void unionBySize(int[] parent, int[] size, int u, int v){
        int upu = findPar(u, parent);
        int upv = findPar(v, parent);

        if(upv == upu) return;

        if(size[upu] > size[upv]){
            size[upu] += size[upv];
            parent[upv] = upu;
        }else{
            size[upv] += size[upu];
            parent[upu] = upv;
        }
    }

    public static int findPar(int n, int[] arr){
        if(n == arr[n]) return n;
        arr[n] = findPar(arr[n], arr);
        return arr[n];
    }
}
