package com.iterator;

import java.util.*;

public class Main {

    public static void main(String[] args) {

        ArrayList<Integer> numbers = new ArrayList<>();

        numbers.add(10);
        numbers.add(20);
        numbers.add(30);

        Iterator<Integer> itr = numbers.iterator();

        while(itr.hasNext()) {

            System.out.println(itr.next());

        }
    }
}
