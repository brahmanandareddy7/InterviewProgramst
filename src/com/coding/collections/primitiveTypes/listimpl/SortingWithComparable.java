package com.coding.collections.primitiveTypes.listimpl;

import java.util.ArrayList;
import java.util.Collections;

public class SortingWithComparable {
    public static void main(String[] args) {
        ArrayList<Student> students=new ArrayList<>();
        students.add(new Student("brahma",2000,98));
        students.add(new Student("raju",1010,98));
        students.add(new Student("ramu",1020,98));
        students.add(new Student("bhema",1200,98));
        Collections.sort(students);

        System.out.println(students);
    }
}
