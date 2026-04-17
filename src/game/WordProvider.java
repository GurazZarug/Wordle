package game;

import java.io.IOException;

public interface WordProvider {
    String randomWord(int length) throws IOException;
}
