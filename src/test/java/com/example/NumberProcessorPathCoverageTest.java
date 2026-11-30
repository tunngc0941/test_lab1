package com.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class NumberProcessorPathCoverageTest {

    private final NumberProcessor processor = new NumberProcessor();

    @Test
    void returnsZeroWhenLoopHasNoIterations() {
        assertEquals(0, processor.sumPositiveEvens(new int[0]));
    }

    @Test
    void skipsNonPositiveNumbers() {
        assertEquals(0, processor.sumPositiveEvens(new int[] { -2 }));
    }

    @Test
    void skipsPositiveOddNumbers() {
        assertEquals(0, processor.sumPositiveEvens(new int[] { 3 }));
    }

    @Test
    void addsPositiveEvenNumbers() {
        assertEquals(2, processor.sumPositiveEvens(new int[] { 2 }));
    }

    @Test
    void followsBranchesAcrossMultipleIterations() {
        assertEquals(8, processor.sumPositiveEvens(new int[] { 2, -4, 3, 6 }));
    }
}
