package Chess;

import Chess.core.Piece;
import Chess.core.Position;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class PositionUtils {
    public static void assertEqualPositions(Position expected, Position actual) {
        Piece[] expBoard = expected.board();
        Piece[] actBoard = actual.board();

        for (int i=0; i<64; i++) {
            assertEquals(expBoard[i], actBoard[i]);
        }

        assertEquals(expected.whiteToMove(), actual.whiteToMove());
        assertEquals(expected.castlingRights(), actual.castlingRights());
        assertEquals(expected.enPassantSquare(), actual.enPassantSquare());
        assertEquals(expected.halfMoveNumber(), actual.halfMoveNumber());
        assertEquals(expected.moveNumber(), actual.moveNumber());
    }
}
