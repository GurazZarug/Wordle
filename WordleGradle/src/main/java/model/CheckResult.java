package model;

public class CheckResult {
    public static Result checkLetter(char letter, int position, String word) {
        if (letter == word.charAt(position)) {
            return Result.CORRECT;
        } else if (word.contains(String.valueOf(letter))) {

            return Result.MISPLACED;
        } else {
            return Result.INCORRECT;
        }
    }
}
