package com.adrign93.BatchDemo.util;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.function.BiFunction;
import java.util.function.Function;

/**
 * Utility class providing reusable functional utilities.
 * <p>
 * This class contains static functional implementations that can be used throughout the application.
 * It is designed to be non-instantiable.
 */
public class FunctionsUtils {

    private FunctionsUtils() {}

    public static BiFunction<Double, Double, Double> calculateNetIncome = (Double price, Double taxesPer) ->  price - (price * taxesPer / 100) ;

    public static Function<String, LocalDate> formatDate = (String date) -> LocalDate.parse(date, DateTimeFormatter.ofPattern("yyyy-MM-dd"));
}
