package game;

import model.CheckResult;
import model.Result;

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

    public int getAttempt() {
        return attempt;
    }

    public String getSecretWord() {
        return secretWord;
    }

    public Result[] checkSecretWord(String word) {
        Result[] results = new Result[secretWord.length()];
        for (int i = 0; i < results.length; i++) {
            results[i] = CheckResult.checkLetter(word.charAt(i), i, secretWord);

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