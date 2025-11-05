package com.example.trainJava.utils;

import com.example.trainJava.interfaces.Animal;
import com.example.trainJava.model.generic.Dog;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.function.Function;

public class GenericUtils {
    public static <T> void printTwice(T value) {
        System.out.println(value);
        System.out.println(value);
    }

    public static <T> T getFirst(T[] array) {
        return array.length > 0 ? array[0] : null;
    }

    public static double sumList(List<? extends Number> list) {
        return list.isEmpty() ? 0.0 : list.stream().mapToDouble(Number::doubleValue).sum();
    }

    public static <T, R> R convert(T input, Function<T, R> mapper) {
        return mapper == null ? null : mapper.apply(input);
    }

    public static <T extends Animal> T heavier(T a1, T a2) {
        return a1.getWeight() > a2.getWeight() ? a1 : a2;
    }

    public static <T> void copyList(List<T> src, List<? super T> dest) {
        dest.addAll(src);
    }

    public static void main(String[] args) {
        printTwice("Java");
        System.out.println(getFirst(new Integer[]{1,2,3}));
        System.out.println(sumList(Arrays.asList(1,2.5,3)));
        System.out.println(Optional.ofNullable(convert("42", Integer::parseInt)));

        Dog d1 = new Dog(10.0);
        Dog d2 = new Dog(20.0);
        System.out.println(heavier(d1, d2).getWeight());
    }
}

