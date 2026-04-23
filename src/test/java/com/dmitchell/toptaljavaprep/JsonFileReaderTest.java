package com.dmitchell.toptaljavaprep;

import com.dmitchell.toptaljavaprep.model.Meal;
import com.dmitchell.toptaljavaprep.service.JsonFileReader;
import com.fasterxml.jackson.core.type.TypeReference;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class JsonFileReaderTest {

    private final JsonFileReader jsonFileReader = new JsonFileReader();

    @Test
    void shouldLoadMealsJson() {
        List<Meal> meals = jsonFileReader.readListFromResource(
                "meals.json",
                new TypeReference<List<Meal>>() {}
        );

        assertNotNull(meals);
        assertFalse(meals.isEmpty());
        assertEquals("Pasta Carbonara", meals.get(0).getName());
    }
}