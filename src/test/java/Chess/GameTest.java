package Chess;

import org.junit.jupiter.api.Test;

import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.InputStreamReader;


class GameTest {

    @Test
    void testFoolsMate() {

        String input = """
        f2f3
        e7e5
        g2g4
        d8h4
        """;

        System.setIn(new ByteArrayInputStream(input.getBytes()));

        Game game = new Game(
                new BufferedReader(
                        new InputStreamReader(System.in)));

        game.runGame();
    }
}