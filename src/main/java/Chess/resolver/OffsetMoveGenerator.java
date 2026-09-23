package Chess.resolver;

import Chess.core.Move;
import Chess.core.Piece;
import Chess.core.Position;

import java.util.ArrayList;
import java.util.List;

public class OffsetMoveGenerator {

    static public List<Move> generate(int fromSquare, Position position, int[][] offsets) {
        List<Move> moves = new ArrayList<>();
        var board = position.board();

        for (var offset : offsets) {
            int newRank = Edges.rank(fromSquare) + offset[0];
            int newFile = Edges.file(fromSquare) + offset[1];

            if (newRank < 0 || newRank > 7 ||
                    newFile < 0 || newFile > 7) {
                continue;
            }

            int toSquare = newRank * 8 + newFile;

            if (!(board[toSquare] instanceof  Piece p &&
                    p.colour() == position.isWhiteToMove())) {
                moves.add(new Move(fromSquare, toSquare, null));
            }
        }

        return moves;
    }
}
