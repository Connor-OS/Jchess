package Chess;

public record Position(
        Piece[] board,
        boolean whiteToMove,
//        CastlingRights castlingRights, // TODO: add castling
//        int enPassantSquare, // TODO: add en Passant
        int MoveNumber
) {

    public static final int NO_SQUARE = -1;

    public Piece pieceAt(int square) {
        return board[square];
    }

    public boolean isEmpty(int square) {
        return board[square] == null;
    }

    public int file(int square) {
        return square % 8;
    }

    public int rank(int square) {
        return square / 8;
    }

    public boolean isLeftEdge(int square) {
        //Simply checks if square is in H file, so can be used to check it has looped back from left to right edge, or if
        return file(square+1) == 0;
    }

    public boolean isRightEdge(int square) {
        // Simply checks if square is in A file, so can be used to check it has looped back from right to left edge, or if
        return file(square) == 0;
    }

    public boolean isLeftOrHorizontalEdge(int square) {
        //checks if square has looped back from left to right edge
        return isLeftEdge(square) || isHorizontalEdge(square);
    }

    public boolean isRightOrHorizontalEdge(int square) {
        // Checks if square has looped back from right to left edge
        return isRightEdge(square) || isHorizontalEdge(square);
    }

    public boolean isTopEdge(int square) {
        // Check if square is out of bounds
        return square > 63;
    }

    public boolean isBottomEdge(int square) {
        // Check if square is out of bounds
        return square < 0;
    }

    public boolean isHorizontalEdge(int square) {
        return isTopEdge(square) || isBottomEdge(square);
    }

    public boolean isVerticalEdge(int square) {
        return isLeftEdge(square) ||
                isRightEdge(square);
    }

    public boolean isEdge(int square) {
        return isHorizontalEdge(square) || isVerticalEdge(square);
    }

    public boolean isWhiteToMove() {
        return whiteToMove;
    }
}