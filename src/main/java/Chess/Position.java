package Chess;

public record Position(
        Piece[] board,
        boolean whiteToMove,
        int castlingRights,  // bitmask: bit0=white king side, bit1=white queen side, bit2=black king side, bit3=black queen side
        int enPassantSquare,
        int moveNumber
) {

    static final int CASTLING_WK = 1;
    static final int CASTLING_WQ = 2;
    static final int CASTLING_BK = 4;
    static final int CASTLING_BQ = 8;
    static final int CASTLING_ALL = CASTLING_WK | CASTLING_WQ | CASTLING_BK | CASTLING_BQ;

    boolean hasWhiteKingSideCastling() { return (castlingRights & CASTLING_WK) != 0; }
    boolean hasWhiteQueenSideCastling() { return (castlingRights & CASTLING_WQ) != 0; }
    boolean hasBlackKingSideCastling() { return (castlingRights & CASTLING_BK) != 0; }
    boolean hasBlackQueenSideCastling() { return (castlingRights & CASTLING_BQ) != 0; }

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
