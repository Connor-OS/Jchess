package Chess.cli;

import Chess.PositionMocks;
import org.junit.jupiter.api.Test;

import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.InputStreamReader;


class GameTest {

    @Test
    void testMoves() {
        String input = """
        e2e4
        e7e5
        g1f3
        b8c6
        f1c4
        g8f6
        """;

        System.setIn(new ByteArrayInputStream(input.getBytes()));

        Game game = new Game(
                new BufferedReader(
                        new InputStreamReader(System.in)),
                PositionMocks.initialPosition);

        game.runGame();

//        assertEquals(game.position, PositionMocks.openingPosition);
    }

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
                        new InputStreamReader(System.in)),
                PositionMocks.initialPosition);

        game.runGame();
    }
}