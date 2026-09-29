package Chess.resolver;

import Chess.core.Move;
import Chess.core.Position;

import java.util.ArrayList;
import java.util.List;

import static Chess.resolver.IsSquareAttacked.isSquareAttacked;

public class castlingMoveGenerator {

    public static List<Move> generate(Position position, boolean inCheck) {
        List<Move> moves = new ArrayList<>();
        var board = position.board();

        if (inCheck) {
            return moves;
        }

        // Castling
        if (!inCheck && position.kingSideCastlingMove() instanceof Move kingSide) {
            for (int square=kingSide.fromSquare()+1; square<kingSide.toSquare(); square++) {
                if (board[square] != null || isSquareAttacked(position, square)) {
                    break;
                }
                moves.add(kingSide);
            }
        }

        if (!inCheck && position.queenSideCastlingMove() instanceof Move queenSide) {
            for (int square=queenSide.fromSquare()-1; square<queenSide.toSquare(); square--) {
                if (board[square] != null || isSquareAttacked(position, square)) {
                    break;
                }
                moves.add(queenSide);
            }
        }

        return moves;
    }
}
