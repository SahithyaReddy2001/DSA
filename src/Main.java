import graph.*;

import java.lang.reflect.Array;
import java.util.*;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        ArrayList<ArrayList<Integer>> list = new ArrayList<>();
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


        list.add(new ArrayList<>(Arrays.asList(1)));
        list.add(new ArrayList<>(Arrays.asList(2)));
        list.add(new ArrayList<>(Arrays.asList(3)));
        list.add(new ArrayList<>(Arrays.asList(4)));
        list.add(new ArrayList<>());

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
        System.out.println(KosarajuAlgo.countSCC(list));
    }




}
