package com.example.trainJava.model.lesson1;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class CarDTO {
    private int id;
    private String name;
    private FuelType fuelType;
}
