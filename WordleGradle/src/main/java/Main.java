import game.GameStarter;
import model.GameStatus;

import java.io.IOException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws IOException {
        GameStarter gameStarter = new GameStarter();
        Scanner scanner = new Scanner(System.in);
        GameStatus gameStatus = new GameStatus();
        while (true) {
            System.out.println("To play: 1, to exit: 2, to view your stats: 0");
            String choice = scanner.nextLine();
            if (choice.equals("2")) {
                System.out.println("Fuck you");
                break;

            }
            else if (choice.equals("1")) {
                gameStarter.playGame();
            }
            else if (choice.equals("0")) {
                gameStatus.gameStats();
        }
        }

    }
}