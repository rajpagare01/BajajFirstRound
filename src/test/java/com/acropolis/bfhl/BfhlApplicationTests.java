package com.acropolis.bfhl;

import com.acropolis.bfhl.dto.BfhlRequest;
import com.acropolis.bfhl.dto.BfhlResponse;
import com.acropolis.bfhl.service.BfhlService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class BfhlApplicationTests {

    @Autowired
    private BfhlService bfhlService;

    @Test
    void testExampleA() {
        BfhlRequest request = new BfhlRequest();
        request.setData(Arrays.asList("a", "1", "334", "4", "R", "$"));
        
        BfhlResponse response = bfhlService.processData(request);
        
        assertTrue(response.isSuccess());
        assertEquals("raj_pagare_23072004", response.getUserId());
        assertEquals("rajpagare231013@acropolis.in", response.getEmail());
        assertEquals("0827CS231208", response.getRollNumber());
        
        assertEquals(List.of("1"), response.getOddNumbers());
        assertEquals(Arrays.asList("334", "4"), response.getEvenNumbers());
        assertEquals(Arrays.asList("A", "R"), response.getAlphabets());
        assertEquals(List.of("$"), response.getSpecialCharacters());
        assertEquals("339", response.getSum());
        assertEquals("Ra", response.getConcatString());
    }

    @Test
    void testExampleB() {
        BfhlRequest request = new BfhlRequest();
        request.setData(Arrays.asList("A", "ABCD", "DOE"));
        
        BfhlResponse response = bfhlService.processData(request);
        
        assertTrue(response.isSuccess());
        assertEquals(Arrays.asList("A", "ABCD", "DOE"), response.getAlphabets());
        assertEquals("EoDdCbAa", response.getConcatString());
        assertEquals("0", response.getSum());
    }

    @Test
    void testExampleC() {
        BfhlRequest request = new BfhlRequest();
        request.setData(Arrays.asList("10", "20", "30"));
        
        BfhlResponse response = bfhlService.processData(request);
        
        assertTrue(response.isSuccess());
        assertEquals(Arrays.asList("10", "20", "30"), response.getEvenNumbers());
        assertTrue(response.getOddNumbers().isEmpty());
        assertTrue(response.getAlphabets().isEmpty());
        assertEquals("60", response.getSum());
        assertEquals("", response.getConcatString());
    }
}
