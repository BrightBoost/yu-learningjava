package com.pluralsight.recap;

import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;

public class App {
    public static void main(String[] args) {
        Animal a = new Horse();
        a.makeSound();

        final int x = 7;

        Integer blabla = 9;
        doSomething(blabla);

        long xyz = 2;
        int tuv = (int) xyz;

        ArrayList<Integer> nrs = new ArrayList<>();
        nrs.add(blabla);
        nrs.add(2);

        Animal animal = new Animal();
        Horse h = (Horse) a;

        System.out.println(nrs.get(0));

    }

    public static void doSomething(int x) {
        LocalDate localDate = LocalDate.now();
    }
}
