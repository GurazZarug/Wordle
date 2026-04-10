import game.StartGame;
import model.GameStatus;

import java.io.IOException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws IOException {
        StartGame startGame = new StartGame();
        Scanner scanner = new Scanner(System.in);
        GameStatus gameStatus = new GameStatus();
        while (true) {
            System.out.println("Чтобы играть: 1, чтобы выйти 2");
            String choice = scanner.nextLine();
            if (choice.equals("2")) {
                System.out.println("Хуй соси");
                break;

            }
            else if (choice.equals("1")) {
                startGame.playGame();
            }
            else if (choice.equals("0")) {
                gameStatus.gameStats();
        }
        }

    }
}