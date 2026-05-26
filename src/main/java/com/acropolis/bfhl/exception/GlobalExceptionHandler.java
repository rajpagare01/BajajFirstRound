package com.acropolis.bfhl.exception;

import com.acropolis.bfhl.dto.BfhlResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.util.Collections;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(Exception.class)
    public ResponseEntity<BfhlResponse> handleException(Exception ex) {
        BfhlResponse response = new BfhlResponse();
        response.setSuccess(false);
        response.setUserId("raj_pagare_23072004");
        response.setEmail("rajpagare231013@acropolis.in");
        response.setRollNumber("0827CS231208");
        response.setOddNumbers(Collections.emptyList());
        response.setEvenNumbers(Collections.emptyList());
        response.setAlphabets(Collections.emptyList());
        response.setSpecialCharacters(Collections.emptyList());
        response.setSum("0");
        response.setConcatString("");
        
        return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
