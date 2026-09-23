package Chess.resolver;

import Chess.core.Move;
import Chess.core.Piece;
import Chess.core.Position;

import java.util.ArrayList;
import java.util.List;

public class SlideMoveGenerator {

    static public List<Move> generate(int fromSquare, Position position, int[] directions) {
        List<Move> moves = new ArrayList<>();
        var board = position.board();

        for (var direction: directions) {
            int toSquare = fromSquare;
            while (!Edges.edgeDetect(toSquare, (toSquare += direction))) {
                if (board[toSquare] instanceof Piece p) { // hit a piece
                    // take enemy piece
                    if (p.colour() != position.isWhiteToMove()) {
                        moves.add(new Move(fromSquare, toSquare, null));
                    }
                    break;
                }
                // empty square move
                moves.add(new Move(fromSquare, toSquare, null));
            }

        }
        return moves;
    }
}
