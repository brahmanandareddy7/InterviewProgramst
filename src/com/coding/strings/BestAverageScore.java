package com.coding.strings;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class BestAverageScore {
    public static void main(String[] args) {
        String  [][] arrayString={
                {"Ram", "100"},
                {"Shyam", "90"},
                {"Ram", "70"}
        };
        Map<String, List<Integer>> map=new HashMap<>();
        for (String[] s:arrayString){
            if(!map.containsKey(s[0]))
                map.put(s[0],new ArrayList<>());

            map.get(s[0]).add(Integer.valueOf(s[1]));

        }

        for(Map.Entry<String,List<Integer>> entry:map.entrySet()){
            String name=entry.getKey();
            int sum=0;
            for (int integer:entry.getValue()){
                sum+=integer;
            }
            int avg=sum/entry.getValue().size();

            System.out.println(name +" average "+avg);
        }
    }
}
