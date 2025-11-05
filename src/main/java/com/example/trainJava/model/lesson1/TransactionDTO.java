package com.example.trainJava.model.lesson1;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class TransactionDTO {
    private String uuid;
    private Long totalInCents;
}
