package com.adrign93.BatchDemo.util;


import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;

class FunctionsUtilsTest {

    @Test
    void test_calculateNetIncome_OK() {
        Double price = 100.0;
        Double taxesPer = 15.0;
        Double expectedNetIncome = 85.0;

        Double result = FunctionsUtils.calculateNetIncome.apply(price, taxesPer);

        assertEquals(expectedNetIncome, result);
    }

    @Test
    void test_formatDate_OK() {
        String date = "2022-01-01";
        LocalDate expectedDate = LocalDate.of(2022, 1, 1);

        LocalDate result = FunctionsUtils.formatDate.apply(date);

        assertEquals(expectedDate, result);
    }

}