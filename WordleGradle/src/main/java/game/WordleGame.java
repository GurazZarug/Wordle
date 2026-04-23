package game;

import model.CheckResult;
import model.Result;

import java.util.HashMap;
import java.util.Map;

public class WordleGame {
    private String secretWord;
    private int attempt;
    private boolean win;
    private static final int MAX_ATTEMPTS = 6;

    public WordleGame(String secretWord) {
        this.secretWord = secretWord;
    }


    public boolean isWin() {
        return win;
    }

    public int getAtteпmpt() {
        return attempt;
    }

    public String getSecretWord() {
        return secretWord;
    }

    public Result[] checkSecretWord(String word) {
        Result[] results = new Result[secretWord.length()];
        Map<Character, Integer> letterCount = new HashMap<>();
        for (int i = 0; i < secretWord.length(); i++) {
            if (word.charAt(i) != secretWord.charAt(i)) {
                char c = secretWord.charAt(i);
                letterCount.put(c, letterCount.getOrDefault(c, 0) + 1);
            }
        }

        for (int i = 0; i < secretWord.length(); i++) {
            if (word.charAt(i) == secretWord.charAt(i)) {
                results[i] = Result.CORRECT;
            }
        }

        for (int i = 0; i < secretWord.length(); i++) {
            if (results[i] == Result.CORRECT) continue;
            char c = word.charAt(i);
            if (letterCount.getOrDefault(c, 0) > 0) {
                results[i] = Result.MISPLACED;
                letterCount.put(c, letterCount.get(c) - 1);
            } else {
                results[i] = Result.INCORRECT;
            }
        }

        attempt++;
        boolean allCorrect = true;
        for (Result result : results) {
            if (result != Result.CORRECT) {
                allCorrect = false;
            }
        }
        win = allCorrect;
        return results;

    }
}