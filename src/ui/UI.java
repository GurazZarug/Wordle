package ui;

import model.Result;

import java.io.IOException;

public interface UI {
    String inputWord(int length);
    int chooseWordLength();
    void showResult(Result[] results, String word);
}
