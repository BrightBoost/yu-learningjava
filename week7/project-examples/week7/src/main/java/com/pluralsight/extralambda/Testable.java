package com.pluralsight.extralambda;

@FunctionalInterface
public interface Testable<T> {
    boolean test(T t);
}
