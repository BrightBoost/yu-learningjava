package com.pluralsight.extralambda;

import java.util.function.Predicate;
import java.util.stream.Stream;

public class App {
    public static void main(String[] args) {
        // complete the code
        // return true if String is not equal to "blabla"
        Testable<String> testBlabla = t -> !t.equals("blabla");
    }
}
