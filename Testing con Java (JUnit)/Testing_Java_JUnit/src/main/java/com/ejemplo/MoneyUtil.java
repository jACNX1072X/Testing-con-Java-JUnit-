package com.ejemplo;

public class MoneyUtil {

    private MoneyUtil() {
    }

    public static String format(double amount) {
        if (amount < 0) {
            throw new IllegalArgumentException("Negative amounts not allowed");
        }
        return String.format("$%.2f", amount);
    }
}
