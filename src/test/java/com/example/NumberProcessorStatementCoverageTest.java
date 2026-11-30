package com.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class NumberProcessorStatementCoverageTest {

    @Test
    void sumsOnlyPositiveEvenNumbers() {
        NumberProcessor processor = new NumberProcessor();
        int[] numbers = { 2, -4, 3, 5, 0, 6 };

        assertEquals(8, processor.sumPositiveEvens(numbers));
    }
}
