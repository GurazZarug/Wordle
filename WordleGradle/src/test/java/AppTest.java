import model.Result;
import game.WordleGame;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class AppTest {
    private WordleGame game;
    @BeforeEach
    public void setUp() {
       game = new WordleGame("apple");
    }
    @Test
    public void win() {
        game.checkSecretWord("apple");
        assertTrue(game.isWin());
    }
    @Test
    public void attempt() {
        game.checkSecretWord("banan");
        game.checkSecretWord("cocos");
        assertEquals(2, game.getAttempt());
    }
    @Test
    public void notWin() {
        game.checkSecretWord("banan");
        assertFalse(game.isWin());
    }
    @Test
    public void incorrect() {
        Result[] results = game.checkSecretWord("cocos");
        assertEquals(Result.INCORRECT, results[0]);
    }
}

