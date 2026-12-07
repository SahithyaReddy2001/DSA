package graph;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ArticulationPoint {

    /*
    Given an undirected graph with V vertices.The graph is represented as a 2D array edges[][], where each element edges[i] = [u, v] indicates an undirected edge between vertices u and v.
    Return all the articulation points (or cut vertices) in the graph. An articulation point is a vertex whose removal, along with all its connected edges, increases the number of connected components in the graph.
    The given graph may be disconnected, i.e., it may consist of more than one connected component.
    If no such point exists, return {-1}.

    Examples :
    Input: V = 5, edges[][] = [[0, 1], [1, 4], [4, 3], [4, 2], [2, 3]]
    Output: [1, 4]
    Explanation: Removing the vertex 1 or 4 will disconnects the graph as-

    Input: V = 4, edges[][] = [[0, 1], [0, 2]]
    Output: [0]
    Explanation: Removing the vertex 0 will increase the number of disconnected components to 3.

    Constraints:
    1 ≤ V, edges.size() ≤ 104
    0 ≤ edges[i][j] < V
    edges[i].size() = 2
    */

    public static int timer = 1;
    public static  ArrayList<Integer> articulationPoints(int n, int[][] edges) {
        int[] time = new int[n];
        int[] minTime = new int[n];
        int[] visited = new int[n];

        List<List<Integer>> adj = new ArrayList<>();

        for(int i=0; i<n; i++){
            adj.add(new ArrayList<>());
        }

        for(int i=0; i<edges.length; i++){
            int u = edges[i][0];
            int v = edges[i][1];
            adj.get(u).add(v);
            adj.get(v).add(u);
        }

        int[]  ans = new int[n];

        for(int i=0; i<n; i++){
            if(visited[i] == 0){
                dfs(adj, time, minTime, visited, -1, i, ans);
            }
        }

        ArrayList<Integer> l = new ArrayList<>();
        for(int i=0; i<n; i++){
            if(ans[i] == 1){
                l.add(i);
            }
        }
        if(l.isEmpty()) l.add(-1);
        return l;
    }

    public static void dfs(List<List<Integer>> adj, int[] time, int[] minTime, int[] visited, int parent, int current, int[] ans){
        visited[current] = 1;
        time[current] = minTime[current] = timer;
        timer++;
        int child = 0;
        for(Integer i: adj.get(current)){
            if(i != parent){
                if(visited[i] == 1){
                    minTime[current] = Math.min(time[i], minTime[current]);
                }else{
                    dfs(adj, time, minTime, visited, current, i, ans);

                    if(minTime[i] >= time[current] && parent != -1){
                        ans[current] = 1;
                    }
                    child++;

                    minTime[current] = Math.min(minTime[current], minTime[i]);
                }
            }
        }
        if(child>1 && parent == -1){
            ans[current] = 1;
        }
    }
}
