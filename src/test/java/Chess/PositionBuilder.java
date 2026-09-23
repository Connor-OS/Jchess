package Chess;

import Chess.core.Piece;
import Chess.core.Position;

import static Chess.utils.Utils.uciToSquare;

public class PositionBuilder {
    Piece[] board = new Piece[64];
    boolean whiteToMove = true;
    int castlingRights = 0b1111;
    int enPassantSquare = -1;
    int halfMoveNumber = 0;
    int moveNumber = 1;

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

    public PositionBuilder castlingRights(int castlingRights) {
        this.castlingRights = castlingRights;
        return this;
    }

    public PositionBuilder enPassantSquare(int enPassantSquare) {
        this.enPassantSquare = enPassantSquare;
        return this;
    }

    public PositionBuilder moveNumber(int moveNumber) {
        this.moveNumber = moveNumber;
        return this;
    }

    public Position build() {
        return new Position(board, whiteToMove, castlingRights, enPassantSquare, halfMoveNumber, moveNumber);
    }
}
