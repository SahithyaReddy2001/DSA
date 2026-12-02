import graph.*;

import java.lang.reflect.Array;
import java.util.*;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        List<List<Integer>> list = new ArrayList<>();
//        list.add(Arrays.asList(1,3));
//        list.add(Arrays.asList(0,2,3));
//        list.add(Arrays.asList(1,6));
//        list.add(Arrays.asList(0,4));
//        list.add(Arrays.asList(3,5));
//        list.add(Arrays.asList(4,6));
//        list.add(Arrays.asList(2,5,7,8));
//        list.add(Arrays.asList(6,8));
//        list.add(Arrays.asList(6,7));
//        list.add(Arrays.asList());


        list.add(Arrays.asList(1,2));
        list.add(Arrays.asList(0,3));
        list.add(Arrays.asList(0,1));
        list.add(Arrays.asList(0,2));
        list.add(Arrays.asList(1,3));

//        System.out.println(FindEventualSafeStates.eventualSafeNodes(list.stream()
//                .map(subList -> subList.stream().mapToInt(Integer::intValue).toArray())
//                .toArray(int{}{}::new)));
//
        ArrayList<ArrayList<ArrayList<Integer>>> adj = new ArrayList<>(List.of(
                new ArrayList<>(List.of(
                        new ArrayList<>(List.of(1, 1)),
                        new ArrayList<>(List.of(2, 6))


                )),
                new ArrayList<>(List.of(
                        new ArrayList<>(List.of(0, 1)),
                        new ArrayList<>(List.of(2, 3))
                )),
                new ArrayList<>(List.of(
                        new ArrayList<>(List.of(0, 6)),
                        new ArrayList<>(List.of(1, 3))
                ))
        ));

        String[][] accountsArray = new String[][] {{"Alex","Alex5@m.co","Alex4@m.co","Alex0@m.co"},{"Ethan","Ethan3@m.co","Ethan3@m.co","Ethan0@m.co"},{"Kevin","Kevin4@m.co","Kevin2@m.co","Kevin2@m.co"},{"Gabe","Gabe0@m.co","Gabe3@m.co","Gabe2@m.co"},{"Gabe","Gabe3@m.co","Gabe4@m.co","Gabe2@m.co"}};

        List<List<String>> accounts = Arrays.stream(accountsArray)
                .map(Arrays::asList)
                .collect(Collectors.toList());
        System.out.println(AccountsMerge.accountsMerge(accounts));
    }

    public List<List<String>> accountsMerge(List<List<String>> accounts) {
        HashMap<String, Integer> map = new HashMap<>();
        List<List<String>> list = new ArrayList<>();
        int n = accounts.size();
        int[] parent = new int[n];
        int[] size = new int[n];

        for(int i=0; i<n; i++){
            size[i] = 1;
            parent[i] = i;
            list.add(new ArrayList<>());
        }

        for(int i=0; i<n; i++){
            for(String s: accounts.get(i)){
                if(!map.containsKey(s)){
                    map.put(s, i);
                }else{
                    unionBySize(parent, size, i, map.get(s));
                }
            }
        }

        for(Map.Entry<String, Integer> entry: map.entrySet()){
            String s = entry.getKey();
            int i = entry.getValue();
            list.get(findPar(i, parent)).add(s);
        }

        int i=0;
        for(List<String> l: list){
            if(!l.isEmpty()){
                Collections.sort(l);
                l.add(0, accounts.get(i).getFirst());
            }
            i++;
        }

        list = list.stream().filter(temp -> !temp.isEmpty()).collect(Collectors.toList());
        return list;

    }

    public void unionBySize(int[] parent, int[] size, int u, int v){
        int upu = findPar(u, parent);
        int upv = findPar(v, parent);
        if(upu != upv){
            if(size[upu] > size[upv]){
                size[upu] += size[upv];
                parent[upv] = upu;
            }else{
                size[upv] += size[upu];
                parent[upu] = upv;
            }
        }
    }

    public int findPar(int n, int[] arr){
        if(n==arr[n]) return arr[n];
        arr[n] = findPar(arr[n], arr);
        return arr[n];
    }



}
