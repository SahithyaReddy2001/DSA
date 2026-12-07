package graph;

import java.util.ArrayList;
import java.util.Stack;

public class KosarajuAlgo {
    public static int countSCC(ArrayList<ArrayList<Integer>> adj) {
        int[] visited = new int[adj.size()];

        Stack<Integer> stack = new Stack();
        ArrayList<ArrayList<Integer>> reversed = new ArrayList<>();

        for(int i=0; i<adj.size(); i++){
            reversed.add(new ArrayList<>());
            if(visited[i] == 0){
                visited[i] = 1;
                dfs(stack, visited, adj, i);
            }
        }

        for(int i=0; i<adj.size(); i++){
            for(int ele: adj.get(i)){
                reversed.get(ele).add(i);
            }
        }

        int count = 0;
        visited = new int[adj.size()];

        while(!stack.isEmpty()){
            int ele = stack.pop();
            if(visited[ele] == 0){
                visited[ele] = 1;
                count++;
                dfsWithOutStack(visited, reversed, ele);
            }
        }

        return count;


    }

    public static void dfs(Stack<Integer> stack, int[] visited, ArrayList<ArrayList<Integer>> adj, int node){
        for(Integer i: adj.get(node)){
            if(visited[i] == 0){
                visited[i] = 1;
                dfs(stack, visited, adj, i);
            }
        }
        stack.add(node);
    }

    public static void dfsWithOutStack(int[] visited, ArrayList<ArrayList<Integer>> adj, int node){
        for(Integer i: adj.get(node)){
            if(visited[i] == 0){
                visited[i] = 1;
                dfsWithOutStack(visited, adj, i);
            }
        }
    }
}
