package model;

public class GameStatus {
    private static int wins = 0;
    private static int losses = 0;

    public static void addWin() {
        wins++;
    }

    public static void addLosses() {
        losses++;
    }

    public static void gameStats() {
        System.out.println("Твоя статистика:\n Побед: " + wins + "\n Поражений: " + losses);
    }
}