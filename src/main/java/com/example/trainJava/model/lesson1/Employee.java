package com.example.trainJava.model.lesson1;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Getter
@Setter
@AllArgsConstructor
public class Employee {

    private int id;
    private String name;
    private Division division;
    private Date startDt;

}
