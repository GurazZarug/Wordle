package ui.impl;

import model.Result;
import ui.UI;

import java.util.Scanner;

public class Console implements UI {
    Scanner input = new Scanner(System.in);
    public String inputWord(int lenght) {
        while (true) {
            String secretWord = input.nextLine().toLowerCase();
            if (secretWord.length() != lenght) {
                System.out.println("Ебанутый? буквы считай в своем слове");
            }
            else  {
                return secretWord;
            }
        }

    }
    public int chooseWordLength() {
        System.out.println("Добро пожаловать хуесос, напиши из скольки букв будет состоять слово(5,6,7)");
        System.out.println("Если буква находится на своем месте она помечается вот так: [А], если буква правильная но стоит не на своем месте то {A}, а если буквы нет в слове то вообще никак не помечается.");
        int number = input.nextInt();
        input.nextLine();
        return number;
    }
    public void showResult(Result[] results, String word) {
        for (int i = 0; i < results.length; i++) {
            switch (results[i]) {
                case CORRECT ->  System.out.print("[" + word.charAt(i) + "]");
                case INCORRECT -> System.out.print(word.charAt(i));
                case MISPLACED ->  System.out.print("{" + word.charAt(i) + "}");
            }

        }
        System.out.println();
    }

}
