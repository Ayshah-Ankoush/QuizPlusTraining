package com.example.demo.services;

import com.example.demo.models.card;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import static tools.jackson.databind.type.LogicalType.Map;

public class cardStreamTest {

    public static void main (String[] args){
        List <card> cards = Arrays.asList(
                new card("12345", "abcd", LocalDate.now()),
                new card("45678", "cdef", LocalDate.now()),
                new card("98742", "abcd", LocalDate.of(2027,7,27))

        );

        Map<String ,card > partB = cards.stream()
                .collect(Collectors.toMap(card::getFingerprint ,card -> card ,(card1,card2)->card1.getExpiryDate().isAfter(card2.getExpiryDate())?card1 :card2));
        System.out.println(partB);
    }



}
