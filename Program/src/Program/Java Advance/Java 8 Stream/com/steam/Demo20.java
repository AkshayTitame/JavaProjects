package com.steam;
import java.util.Set;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Demo20
{
    public static void main(String[] args) {
        List<String> list1 = Arrays.asList("A","B","C");
        List<String> list2 = Arrays.asList("D","E","F");
        List<String> list3 = Arrays.asList("P","Q","R");

        List<List<String>> groupOfList = Arrays.asList(list1,list2,list3);

        Set<String> collFalttening = groupOfList.stream()
                .flatMap(group -> group.stream())
                .collect(Collectors.toSet());

        collFalttening.forEach(System.out::println);
    }
}
