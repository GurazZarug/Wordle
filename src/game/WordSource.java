package game;

import java.io.IOException;

public interface WordSource {
    String randomWord(int length) throws IOException;
}
