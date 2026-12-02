package graph;

import java.util.*;

public class PrintShortestPath {
    /*
        Given a weighted undirected graph with V vertices numbered from 1 to V and edges represented by 2D array edges[][], where edges[i] = [u, v, w] denotes an undirected edge between vertices u and v with weight w. We are also given two vertices src and dest, find the shortest path from src to dest.
        If multiple shortest paths exist with the same total weight, return the one whose sequence of vertices is lexicographically smallest.
        If no path exists between src and dest, return {-1}.
        Note: The graph contains no negative-weight edges.

        Examples :

        Input: V = 5, edges[][] = [[1, 2, 2], [2, 5, 5], [2, 3, 4], [1, 4, 1], [4, 3, 3], [3, 5, 1]], src = 1, dest = 5
        Output: [1, 4, 3, 5]
        Explanation: The shortest path from vertex 1 to vertex 5 is 1 -> 4 -> 3 -> 5 with a total weight of 5.

        Input: V = 6, edges[][] = [[1, 2, 1], [1, 3, 1], [2, 4, 1], [3, 4, 1], [4, 6, 1], [2, 5, 2], [5, 6, 1]], src = 1, dest = 6
        Output: [1, 2, 4, 6]
        Explanation: There are two shortest paths from 1 to 6 with total weight 3: 1 -> 2 -> 4 -> 6 and 1 -> 3 -> 4 -> 6. Since [1, 2, 4, 6] is lexicographically smaller, it is returned.

        Input: V = 5, edges[][] = [[1,2,4], [2,3,2], [4,5,1]], src = 1, dest = 5
        Output: [-1]
        Explanation: Since there are no edges, so no answer is possible.

        Constraints:

        2 ≤ V ≤ 105
        0 ≤ edges.size() ≤ 2* 105
        1 ≤ src, dest ≤ V
        edges[i].size() = 3
        1 ≤ edges[i][2] ≤ 104
    */

    //This dont work for lexicographically shortest
    public ArrayList<Integer> shortestPath(int V, int[][] edges, int src, int dest) {

        int dist[] = new int[V+1];
        List<List<List<Integer>>> list = new ArrayList();


        for(int i=0; i<V+1; i++){
            list.add(new ArrayList<>());
            dist[i] = Integer.MAX_VALUE;
        }

        dist[src] = 0;

        for(int i=0; i<edges.length; i++){
            list.get(edges[i][0]).add(Arrays.asList(edges[i][1], edges[i][2]));
            list.get(edges[i][1]).add(Arrays.asList(edges[i][0], edges[i][2]));
        }

        PriorityQueue<List<Integer>> queue = new PriorityQueue<>((a, b) -> a.get(0) - b.get(0));
        queue.add(Arrays.asList(0, src));

        ArrayList<Integer> ansList = new ArrayList<>();

        while(!queue.isEmpty()){
            List<Integer> temp = queue.poll();
            int d = temp.getFirst();
            int node = temp.getLast();

            if(dist[node] < d) continue;
            if(node == dest) {
                if(ansList.isEmpty()){
                    ansList = new ArrayList<>(temp);
                }else{
                    ansList = new ArrayList<>(findLexShort(ansList, temp));
                }
            }

            for(List<Integer> l : list.get(node)){
                List<Integer> finList = new ArrayList<>(temp);
                int cNode = l.getFirst();
                int cDis = l.getLast();
                int newDist = d+cDis;
                if(newDist <= dist[cNode]){
                    dist[cNode] = newDist;
                    finList.add(cNode);
                    finList.set(0,newDist);
                    queue.add(finList);
                }
            }
        }

        if(ansList.isEmpty()) {
            ansList.add(-1);
            return ansList;
        }

        return new ArrayList<>(ansList.subList(1, ansList.size()));

    }


    public List<Integer> findLexShort(List<Integer> l1, List<Integer> l2){
        int min = Math.min(l1.size(), l2.size());
        for(int i=0; i< min; i++){
            if(l1.get(i) < l2.get(i)) return l1;
            else if(l1.get(i) > l2.get(i)) return l2;
        }

        if(l1.size() < l2.size()) return l1;
        return l2;
    }

}
