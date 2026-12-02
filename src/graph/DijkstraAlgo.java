package graph;

import java.util.*;

public class DijkstraAlgo {
    //TC: O(E log V)
    //SC: O(V) + O(E)
    public static ArrayList<Integer> dijkstra(ArrayList<ArrayList<ArrayList<Integer>>> adj, int src) {
        ArrayList<Integer> ans = new ArrayList<>();
        for(int i=0; i<adj.size(); i++){
            ans.add(Integer.MAX_VALUE);
        }

        // While loop executes at most O(E) times because
        // a vertex can be inserted multiple times.

        // PriorityQueue poll() = O(log E)
        // PriorityQueue add() = O(log E)

        // All adjacency lists combined = O(E)

        // TC: O(E log E + E)
        // TC: O(E log E) = O(E log V) for a simple graph
        PriorityQueue<List<Integer>> priorityQueue = new PriorityQueue<>((a, b) -> a.get(0) - b.get(0));
        ans.set(src, 0);
        priorityQueue.add(Arrays.asList(0, src));
        while (!priorityQueue.isEmpty()){
            List<Integer> temp = priorityQueue.poll();
            int ele = temp.getLast();
            int dist = temp.getFirst();
            if(ans.get(ele) != dist){
                continue;
            }
            for(List<Integer> l : adj.get(ele)){
                int newDist = l.getLast() + dist;
                if(ans.get(l.getFirst()) > newDist){
                    ans.set(l.getFirst(), newDist);
                    priorityQueue.add(Arrays.asList(newDist, l.getFirst()));
                }
            }

        }

        return ans;
    }

}
