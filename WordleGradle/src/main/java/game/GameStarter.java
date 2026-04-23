package game;

import game.impl.WordReader;
import model.GameStatus;
import model.Result;
import ui.impl.Console;
import ui.UI;

import java.io.IOException;

public class GameStarter {
    private GameStatus gameStatus = new GameStatus();
    public void playGame() throws IOException {
        UI console = new Console();
        int length = console.chooseWordLength();
        WordReader wordReader = new WordReader("words.txt");
        WordleGame wordleGame = new WordleGame(wordReader.randomWord(length));

        while (!wordleGame.isWin() && wordleGame.getAttempt() < 6) {
            String word = console.inputWord(length);
            Result[] results = wordleGame.checkSecretWord(word);
            console.showResult(results, word);

        }
        if (wordleGame.isWin()) {
            System.out.println("Good!");
            gameStatus.addWin();

        }
        else {
            System.out.println("Sucker....");
            System.out.println(wordleGame.getSecretWord());
            gameStatus.addLosses();
        }

    }
}
