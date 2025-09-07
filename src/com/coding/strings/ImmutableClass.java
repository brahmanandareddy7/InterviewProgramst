package com.coding.strings;


import java.util.ArrayList;
import java.util.List;

public final class ImmutableClass {

    private final String name;
    private final int age;
    private final List<Integer> mobileNumbrs;

    public ImmutableClass(String name, int age, List<Integer> mobileNumbrs) {
        this.name = name;
        this.age = age;
        this.mobileNumbrs = new ArrayList<>(mobileNumbrs);
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public List<Integer> getMobileNumbrs() {
        return mobileNumbrs;
    }

    @Override
    public String toString() {
        return "ImmutableClass{" +
                "name='" + name + '\'' +
                ", age=" + age +
                ", mobileNumbrs=" + mobileNumbrs +
                '}';
    }

    public static void main(String[] args) {
        List<Integer> numbers = new ArrayList<>();
        numbers.add(986445422);
        numbers.add(986445422);
        ImmutableClass immutableClass = new ImmutableClass("brahma", 29, numbers);
        System.out.println(immutableClass);


    }
}
