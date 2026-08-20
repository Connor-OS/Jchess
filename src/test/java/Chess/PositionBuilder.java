package Chess;

import static Chess.Utils.uciToSquare;

public class PositionBuilder {
    Piece[] board = new Piece[64];
    boolean whiteToMove = true;
    int MoveNumber = 0;

    public static PositionBuilder empty() {
        return new PositionBuilder();
    }

    public PositionBuilder piece(Piece piece, String... squares) {
        for (var square : squares) {
            board[uciToSquare(square)] = piece;
        }
        return this;
    }

    public PositionBuilder whiteToMove(boolean whiteToMove) {
        this.whiteToMove = whiteToMove;
        return this;
    }

    public PositionBuilder MoveNumber(int MoveNumber) {
        this.MoveNumber = MoveNumber;
        return this;
    }

    public Position build() {
        return new Position(board, whiteToMove, MoveNumber);
    }
}
