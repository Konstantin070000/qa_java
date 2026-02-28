package com.example;

import org.junit.Test;
import java.util.List;

import static org.junit.Assert.assertEquals;

public class FelineTest {

    @Test
    public void getFamily_returnsFelineFamily() {
        Feline feline = new Feline();
        assertEquals("Кошачьи", feline.getFamily());
    }

    @Test
    public void getKittens_withoutParams_returnsOne() {
        Feline feline = new Feline();
        assertEquals(1, feline.getKittens());
    }

    @Test
    public void getKittens_withParams_returnsSameValue() {
        Feline feline = new Feline();
        assertEquals(3, feline.getKittens(3));
    }

    @Test
    public void eatMeat_returnsPredatorFood() throws Exception {
        Feline feline = new Feline();

        List<String> expected = List.of("Животные", "Птицы", "Рыба");

        assertEquals(expected, feline.eatMeat());
    }
}