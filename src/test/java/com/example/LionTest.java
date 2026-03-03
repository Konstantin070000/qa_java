package com.example;

import org.junit.Test;
import org.mockito.Mockito;

import java.util.List;

import static org.junit.Assert.*;

public class LionTest {

    @Test
    public void constructorInvalidSex_throwException() {
        Feline feline = Mockito.mock(Feline.class);

        Exception ex = assertThrows(
                Exception.class,
                () -> new Lion("Кто-то", feline)
        );

        assertEquals(
                "Используйте допустимые значения пола животного - самей или самка",
                ex.getMessage()
        );
    }

    @Test
    public void getKittensReturnsValueFromFeline() throws Exception {
        Feline feline = Mockito.mock(Feline.class);
        Mockito.when(feline.getKittens()).thenReturn(5);

        Lion lion = new Lion("Самец", feline);

        assertEquals(5, lion.getKittens());
    }

    @Test
    public void getKittensCallsFelineGetKittens() throws Exception {
        Feline feline = Mockito.mock(Feline.class);
        Mockito.when(feline.getKittens()).thenReturn(5);

        Lion lion = new Lion("Самец", feline);
        lion.getKittens();

        Mockito.verify(feline).getKittens();
    }

    @Test
    public void getFoodReturnsValueFromFeline() throws Exception {
        Feline feline = Mockito.mock(Feline.class);

        List<String> expected = List.of("Животные", "Птицы", "Рыба");
        Mockito.when(feline.getFood("Хищник")).thenReturn(expected);

        Lion lion = new Lion("Самец", feline);

        assertEquals(expected, lion.getFood());
        Mockito.verify(feline).getFood("Хищник");
    }
}