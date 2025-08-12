package com.michomakeup_backend.games.fast_drawing.util;

import java.util.Arrays;
import java.util.List;
import java.util.Random;

public class WordDictionary {

    private static final List<String> WORDS = Arrays.asList(
            "gato", "sol", "avión", "árbol", "carro", "casa", "luna", "flor", "montaña", "perro"
    );

    private static final Random RANDOM = new Random();

    public static String getRandomWord() {
        return WORDS.get(RANDOM.nextInt(WORDS.size()));
    }
}