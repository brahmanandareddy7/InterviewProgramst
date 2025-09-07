package com.coding.collections.primitiveTypes.listimpl;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class SortingArrayListEx {

    public static void main(String[] args) {
        ArrayList<Integer> integers =new ArrayList<>();
        integers.add(12);
        integers.add(2);
        integers.add(0);
        integers.add(5);
        integers.add(1);

       // Collections.sort(integers,Collections.reverseOrder());
        System.out.println(integers);

        //witm comparator
        integers.sort(Comparator.naturalOrder());
        System.out.println(integers);
        integers.sort(Comparator.reverseOrder());
        System.out.println(integers);

    }
}
