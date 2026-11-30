package com.example;

public class NumberProcessor {

    /**
     * Tính tổng các số nguyên dương chẵn trong mảng.
     * Có 1 vòng lặp (for) và 1 lệnh rẽ nhánh (if).
     */
    public int sumPositiveEvens(int[] numbers) {
        int sum = 0; // S1
        for (int num : numbers) { // S2 (Vòng lặp)
            if (num > 0 && num % 2 == 0) { // S3 (Rẽ nhánh)
                sum += num; // S4
            }
        }
        return sum; // S5
    }

    public static void main(String[] args) {
        NumberProcessor processor = new NumberProcessor();
        int[] sample = { 1, 2, -4, 6, 7 };
        System.out.println("Tổng các số dương chẵn: " + processor.sumPositiveEvens(sample));
    }
}