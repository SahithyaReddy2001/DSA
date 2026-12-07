package graph;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class BridgesInGraphs {
    //TARJAN'S Algo
    /*
    * There are n servers numbered from 0 to n - 1 connected by undirected server-to-server connections forming a
    network where connections[i] = [ai, bi] represents a connection between servers ai and bi.
    Any server can reach other servers directly or indirectly through the network.
    A critical connection is a connection that, if removed, will make some servers unable to reach some other server.
    Return all critical connections in the network in any order.

    Example 1:
    Input: n = 4, connections = [[0,1],[1,2],[2,0],[1,3]]
    Output: [[1,3]]
    Explanation: [[3,1]] is also accepted.

    Example 2:
    Input: n = 2, connections = [[0,1]]
    Output: [[0,1]]

    Constraints:
    2 <= n <= 105
    n - 1 <= connections.length <= 105
    0 <= ai, bi <= n - 1
    ai != bi
    There are no repeated connections.
    */

    public static int timer = 1;
    public static List<List<Integer>> criticalConnections(int n, List<List<Integer>> connections) {
        int[] time = new int[n];
        int[] minTime = new int[n];
        int[] visited = new int[n];

        List<List<Integer>> adj = new ArrayList<>();

        for(int i=0; i<n; i++){
            adj.add(new ArrayList<>());
        }

        for(int i=0; i<connections.size(); i++){
            int u = connections.get(i).get(0);
            int v = connections.get(i).get(1);
            adj.get(u).add(v);
            adj.get(v).add(u);
        }

        List<List<Integer>>  ans = new ArrayList<>();

        for(int i=0; i<n; i++){
            if(visited[i] == 0){
                dfs(adj, time, minTime, visited, -1, i, ans);
            }
        }
        return ans;
    }

    public static void dfs(List<List<Integer>> adj, int[] time, int[] minTime, int[] visited, int parent, int current, List<List<Integer>> ans){
        visited[current] = 1;
        time[current] = minTime[current] = timer;
        timer++;
        for(Integer i: adj.get(current)){
            if(i != parent){
                if(visited[i] == 1){
                    minTime[current] = Math.min(time[i], minTime[current]);
                }else{
                    dfs(adj, time, minTime, visited, current, i, ans);

                    if(minTime[i] > time[current]){
                        ans.add(Arrays.asList(current, i));
                    }

                    minTime[current] = Math.min(minTime[current], minTime[i]);
                }
            }
        }
    }
}
