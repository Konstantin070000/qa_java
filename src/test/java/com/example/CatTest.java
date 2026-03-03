package com.example;

import org.junit.Test;
import java.util.List;

import static org.junit.Assert.assertEquals;

public class CatTest {

    @Test
    public void getSoundReturnsMeow() {
        Cat cat = new Cat(new Feline());
        assertEquals("Мяу", cat.getSound());
    }

    @Test
    public void getFoodReturnsMeatFood() throws Exception {
        Cat cat = new Cat(new Feline());

        List<String> expected = List.of("Животные", "Птицы", "Рыба");

        assertEquals(expected, cat.getFood());
    }
}