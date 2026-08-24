package Chess;

import java.util.*;
import java.util.function.Predicate;

public class MoveResolver {

    private final Position position;
    int kingSquare;

    private int forward = 8;
    private int forwardLeft = 7;
    private int forwardRight = 9;
    private int right = 1;

    int[] rookDirections = {forward, -forward, right, -right};
    int[] bishopDirections = {forwardLeft, -forwardLeft, forwardRight, -forwardRight};
    int[] queenDirections = {forward, -forward, right, -right,
            forwardLeft, -forwardLeft, forwardRight, -forwardRight};

    int[][] knightOffsets = {
            {2, 1},
            {2, -1},
            {-2, 1},
            {-2, -1},
            {1, 2},
            {1, -2},
            {-1, 2},
            {-1, -2}
    };

    int[][] kingOffsets = {
            {1, 1},
            {1, 0},
            {1, -1},
            {0, 1},
            {0, -1},
            {-1, 1},
            {-1, 0},
            {-1, -1}
    };


    public MoveResolver(Position position) {
        this.position = position;

        // flip forwards direction towards the attacking side for black but retain right/left directions
        if (!position.whiteToMove()) {
            forward *= -1;
            forwardLeft = -9;
            forwardRight = -7;
        }
    }


    public PositionState findLegalMoves() {
        // Scan board, when friendly piece is found compute it's moves
        var board = position.board();

        List<Move> moves = new ArrayList<>();
        boolean inCheck = false;
        GameStatus status = GameStatus.ACTIVE;

        for (int square=0; square<64; square++) {

            Piece piece = board[square];
            if (piece == null || piece.colour() != position.whiteToMove()) {
                continue;
            }

            moves.addAll(switch (piece) {
                case WHITE_PAWN, BLACK_PAWN -> PawnMoveGenerator.generate(square, position);
                case WHITE_ROOK, BLACK_ROOK -> SlideMoveGenerator.generate(square, position, rookDirections);
                case WHITE_BISHOP, BLACK_BISHOP -> SlideMoveGenerator.generate(square, position, bishopDirections);
                case WHITE_QUEEN, BLACK_QUEEN -> SlideMoveGenerator.generate(square, position, queenDirections);
                case WHITE_KNIGHT, BLACK_KNIGHT -> OffsetMoveGenerator.generate(square, position, knightOffsets);
                case WHITE_KING, BLACK_KING -> {
                    kingSquare = square;
                    yield OffsetMoveGenerator.generate(square, position, kingOffsets);
                }
            });
        }

        // play each move in moves and check if we're in check after
        moves = moves.stream().filter(this::tryMoveForCheck).toList();

        // if no moves are available then game is over, in either Checkmate or Stalemate
        if (moves.isEmpty()) {
            status = isSquareAttacked(kingSquare) ? GameStatus.CHECKMATE: GameStatus.STALEMATE;
        }

        return new PositionState(moves, status);
    }

    boolean tryMoveForCheck(Move move) {
        // try a pseudo-legal move and return if it results in the king being in check
        var board = position.board();

        int fromSquare = move.fromSquare();
        int toSquare = move.toSquare();

        // make the move on the board
        Piece fromPiece = board[fromSquare];
        Piece toPiece = board[toSquare];
        board[toSquare] = fromPiece;
        board[fromSquare] = null;

        boolean inCheck = isSquareAttacked(fromSquare == kingSquare ?
                toSquare :
                kingSquare);

        // reset board to before the move
        board[fromSquare] = fromPiece;
        board[toSquare] = toPiece;

        return !inCheck;
    }

    boolean isSquareAttacked(int square) {
        var board = position.board();
        int attackSquare;

        // Pawns
        attackSquare = square + forwardLeft;
        if (!Edges.edgeDetect(square, attackSquare) &&
                board[attackSquare] instanceof Piece p &&
                p.isPawn() &&
                p.colour() != position.isWhiteToMove()) {
            return true;
        }

        attackSquare = square + forwardRight;
        if (!Edges.edgeDetect(square, attackSquare) &&
                board[attackSquare] instanceof  Piece p &&
                p.isPawn() &&
                p.colour() != position.isWhiteToMove()) {
            return true;
        }

        // Queens and Rooks
        if (checkSlide(square, forward, Piece.queensAndRooks) ||
                checkSlide(square, -forward, Piece.queensAndRooks) ||
                checkSlide(square, right, Piece.queensAndRooks) ||
                checkSlide(square, -right, Piece.queensAndRooks)) {
            return true;
        }

        // Queens and Bishops
        if (checkSlide(square, forwardLeft, Piece.queensAndBishops) ||
                checkSlide(square, -forwardLeft, Piece.queensAndBishops) ||
                checkSlide(square, forwardRight, Piece.queensAndBishops) ||
                checkSlide(square, -forwardRight, Piece.queensAndBishops)) {
            return true;
        }

        // Knights
        if (checkOffsets(square, knightOffsets, Piece.knights)) {
            return true;
        }

        // King
        return checkOffsets(square, kingOffsets, Piece.kings);
    }


    private boolean checkOffsets(int square, int[][] offsets, Set<Piece> attackPieces) {
        var board = position.board();

        for (var offset : offsets) {
            int newRank = Edges.rank(square) + offset[0];
            int newFile = Edges.file(square) + offset[1];

            if (newRank < 0 || newRank > 7 ||
                    newFile < 0 || newFile > 7) {
                continue;
            }

            int toSquare = newRank * 8 + newFile;

            if (board[toSquare] instanceof  Piece p &&
                    attackPieces.contains(p) &&
                    p.colour() != position.isWhiteToMove()) {
                return true;
            }
        }
        return false;
    }


    private boolean checkSlide(int square, int step, Set<Piece> attackPieces) {
        var board = position.board();

        int toSquare = square;
        while (!Edges.edgeDetect(toSquare, toSquare+=step)) {

            if (board[toSquare] instanceof Piece p) {
                if (attackPieces.contains(p) &&
                        p.colour() != position.isWhiteToMove()) {
                    return true;
                } else {
                    return false;
                }
            }
        }

        return false;
    }
}