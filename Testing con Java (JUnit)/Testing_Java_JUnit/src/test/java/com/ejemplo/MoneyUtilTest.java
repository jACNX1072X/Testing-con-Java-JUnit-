package com.ejemplo;

import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

public class MoneyUtilTest {

    private double entero;
    private double decimal;
    private double negativo;
    private double grande;
    private double muchosDecimales;

    @Before
    public void setUp() {
        entero = 10;
        decimal = 10.5;
        negativo = -5;
        grande = 1000000.99;
        muchosDecimales = 12.34567;
    }

    @Test
    public void testEntero() {
        assertEquals("$10.00", MoneyUtil.format(entero));
    }

    @Test
    public void testDecimal() {
        assertEquals("$10.50", MoneyUtil.format(decimal));
    }

    @Test
    public void testNegativo() {
        try {
            MoneyUtil.format(negativo);
            fail("Se esperaba IllegalArgumentException");
        } catch (IllegalArgumentException e) {
            assertEquals("Negative amounts not allowed", e.getMessage());
        }
    }

    @Test
    public void testCero() {
        assertEquals("$0.00", MoneyUtil.format(0));
    }

    @Test
    public void testValorGrande() {
        assertEquals("$1000000.99", MoneyUtil.format(grande));
    }

    @Test
    public void testMuchosDecimales() {
        assertEquals("$12.35", MoneyUtil.format(muchosDecimales));
    }
}
