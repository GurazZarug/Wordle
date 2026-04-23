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
                System.out.println("You have indicated the wrong number of letters in your word.");
            }
            else  {
                return secretWord;
            }
        }

    }
    public int chooseWordLength() {
        System.out.println("Select the number of letters in the word");
        System.out.println("If the letter is in its place, it is marked like this: [A], if the letter is correct but is not in its place, then {A}, and if the letter is not in the word, then it is not marked at all.");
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
