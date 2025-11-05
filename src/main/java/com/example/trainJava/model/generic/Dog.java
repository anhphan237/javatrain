package com.example.trainJava.model.generic;

import com.example.trainJava.interfaces.Animal;

public class Dog implements Animal {
    private Double weight;

    public Dog(Double weight) {
        this.weight = weight;
    }

    @Override
    public Double getWeight() {
        return this.weight;
    }
}
