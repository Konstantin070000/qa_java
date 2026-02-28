package com.example;

import org.junit.Test;
import org.mockito.Mockito;

import java.util.List;

import static org.junit.Assert.assertEquals;

public class AlexTest {

    @Test
    public void getKittens_returnsZero() throws Exception {
        Feline feline = Mockito.mock(Feline.class);
        Alex alex = new Alex(feline);

        assertEquals(0, alex.getKittens());
    }

    @Test
    public void getFriends_returnsExpectedFriends() throws Exception {
        Feline feline = Mockito.mock(Feline.class);
        Alex alex = new Alex(feline);

        List<String> expected = List.of("Марти", "Глория", "Мелман");
        assertEquals(expected, alex.getFriends());
    }

    @Test
    public void getPlaceOfLiving_returnsNYZoo() throws Exception {
        Feline feline = Mockito.mock(Feline.class);
        Alex alex = new Alex(feline);

        assertEquals("Нью-Йоркский зоопарк", alex.getPlaceOfLiving());
    }
}