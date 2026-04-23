package game.impl;

import game.WordProvider;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class WordReader implements WordProvider {
    private List<String> words;
    private Random random;

    public WordReader(String filePath) throws IOException {
        Path wordsPath = Paths.get(filePath);
        words = Files.readAllLines(wordsPath);
        random = new Random();

    }

    public String randomWord(int length) {
        List<String> filter = new ArrayList<>();
        for (String word : words) {
            if (word.length() == length) {
                filter.add(word);
            }
        }
        int randInt = random.nextInt(filter.size());
        return filter.get(randInt);
    }

    }
