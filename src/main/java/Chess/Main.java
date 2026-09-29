package Chess;

import Chess.cli.Game;
import Chess.core.Position;
import Chess.core.PositionFactory;

import java.io.BufferedReader;
import java.io.InputStreamReader;

public class Main {
    static void main() {

        Position startingPosition = PositionFactory.newGame();

        Game game = new Game(
                new BufferedReader(
                new InputStreamReader(System.in)),
                startingPosition
        );

        game.runGame();
    }
}


