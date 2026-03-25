package com.example.rest.controller;

import com.example.rest.entity.Cat;
import com.example.rest.repository.CatRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;


@ExtendWith(MockitoExtension.class)
class MainControllerTest {


    @Mock
    private CatRepository catRepository;

    @InjectMocks
    private MainController mainController;

    @Test
    void changeCatFailedTest() {
        int id = 1;

        Cat cat = new Cat("Pudge", 5, 5);
        cat.setId(id);
        when(catRepository.existsById(id)).thenReturn(false);

        String expected = "No such row";

        assertEquals(expected, mainController.changeCat(cat));


    }


    @Test
    void changeCatTest() {

        int id = 1;

        Cat cat = new Cat("Pudge", 5, 5);
        cat.setId(id);

        when(catRepository.existsById(id)).thenReturn(true);

        when(catRepository.save(cat)).thenReturn(cat);

        String result = mainController.changeCat(cat);

        String expected = cat.toString();
        assertEquals(expected, result);
    }



}