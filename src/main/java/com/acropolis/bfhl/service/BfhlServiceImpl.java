package com.acropolis.bfhl.service;

import com.acropolis.bfhl.dto.BfhlRequest;
import com.acropolis.bfhl.dto.BfhlResponse;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class BfhlServiceImpl implements BfhlService {

    @Override
    public BfhlResponse processData(BfhlRequest request) {
        BfhlResponse response = new BfhlResponse();
        response.setSuccess(true);
        response.setUserId("raj_pagare_23072004");
        response.setEmail("rajpagare231013@acropolis.in");
        response.setRollNumber("0827CS231208");

        List<String> oddNumbers = new ArrayList<>();
        List<String> evenNumbers = new ArrayList<>();
        List<String> alphabets = new ArrayList<>();
        List<String> specialCharacters = new ArrayList<>();
        List<String> originalAlphabets = new ArrayList<>();
        long sum = 0;

        if (request.getData() != null) {
            for (String item : request.getData()) {
                if (item == null) continue;

                if (item.matches("-?\\d+")) {
                    long num = Long.parseLong(item);
                    sum += num;
                    if (num % 2 == 0) {
                        evenNumbers.add(item);
                    } else {
                        oddNumbers.add(item);
                    }
                } else if (item.matches("[a-zA-Z]+")) {
                    alphabets.add(item.toUpperCase());
                    originalAlphabets.add(item);
                } else {
                    specialCharacters.add(item);
                }
            }
        }

        response.setOddNumbers(oddNumbers);
        response.setEvenNumbers(evenNumbers);
        response.setAlphabets(alphabets);
        response.setSpecialCharacters(specialCharacters);
        response.setSum(String.valueOf(sum));

        StringBuilder allChars = new StringBuilder();
        for (String s : originalAlphabets) {
            allChars.append(s);
        }

        String reversed = allChars.reverse().toString();
        StringBuilder concatString = new StringBuilder();
        boolean upper = true;
        for (char c : reversed.toCharArray()) {
            if (upper) {
                concatString.append(Character.toUpperCase(c));
            } else {
                concatString.append(Character.toLowerCase(c));
            }
            upper = !upper;
        }

        response.setConcatString(concatString.toString());
        return response;
    }
}
