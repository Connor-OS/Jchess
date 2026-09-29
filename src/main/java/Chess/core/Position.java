package Chess.core;

public record Position(
        Piece[] board,
        boolean whiteToMove,
        int castlingRights,  // bitmask: bit0=white king side, bit1=white queen side, bit2=black king side, bit3=black queen side
        int enPassantSquare,
        int halfMoveNumber,
        int moveNumber
) {

    public static final int CASTLING_WK = 0b0001;
    public static final int CASTLING_WQ = 0b0010;
    public static final int CASTLING_BK = 0b0100;
    public static final int CASTLING_BQ = 0b1000;
    public static final int CASTLING_ALL = CASTLING_WK | CASTLING_WQ | CASTLING_BK | CASTLING_BQ;

    public boolean hasWhiteKingSideCastling() { return (castlingRights & CASTLING_WK) != 0; }
    public boolean hasWhiteQueenSideCastling() { return (castlingRights & CASTLING_WQ) != 0; }
    public boolean hasBlackKingSideCastling() { return (castlingRights & CASTLING_BK) != 0; }
    public boolean hasBlackQueenSideCastling() { return (castlingRights & CASTLING_BQ) != 0; }

    public Move kingSideCastlingMove() {
        if (whiteToMove && hasWhiteKingSideCastling()) return new Move(4,6, null);
        if (!whiteToMove && hasBlackKingSideCastling()) return new Move(60,62, null);
        return null;
    }

    public Move queenSideCastlingMove() {
        if (whiteToMove && hasWhiteQueenSideCastling()) return new Move(4,2, null);
        if (!whiteToMove && hasBlackQueenSideCastling()) return new Move(60,58, null);
        return null;
    }

    public static final int NO_SQUARE = -1;

    public Piece pieceAt(int square) {
        return board[square];
    }

    public boolean isEmpty(int square) {
        return board[square] == null;
    }

    public boolean isWhiteToMove() {
        return whiteToMove;
    }
}
