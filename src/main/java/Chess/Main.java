package Chess;

import java.io.BufferedReader;
import java.io.InputStreamReader;

public class Main {
    static void main() {

        Game game = new Game(
                new BufferedReader(
                new InputStreamReader(System.in)));

        game.runGame();
    }
}


