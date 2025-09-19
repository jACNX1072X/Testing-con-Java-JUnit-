package com.ejemplo;

import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

public class FizzBuzzTest {

    private int normal;
    private int multiploDeTres;
    private int multiploDeCinco;
    private int multiploDeAmbos;

    @Before
    public void setUp() {
        normal = 1;
        multiploDeTres = 3;
        multiploDeCinco = 5;
        multiploDeAmbos = 15;
    }

    @Test
    public void testNormal() {
        assertEquals("1", FizzBuzz.convert(normal));
    }

    @Test
    public void testMultiploDeTres() {
        assertEquals("Fizz", FizzBuzz.convert(multiploDeTres));
    }

    @Test
    public void testMultiploDeCinco() {
        assertEquals("Buzz", FizzBuzz.convert(multiploDeCinco));
    }

    @Test
    public void testMultiploDeTresYCinco() {
        assertEquals("FizzBuzz", FizzBuzz.convert(multiploDeAmbos));
    }

    @Test
    public void testOtroNumero() {
        assertEquals("7", FizzBuzz.convert(7));
    }
}
