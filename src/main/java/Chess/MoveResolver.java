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
                case WHITE_PAWN, BLACK_PAWN -> resolvePawnMoves(square);
                case WHITE_ROOK, BLACK_ROOK -> resolveRookMoves(square);
                case WHITE_KNIGHT, BLACK_KNIGHT -> resolveKnightMoves(square);
                case WHITE_BISHOP, BLACK_BISHOP -> resolveBishopMoves(square);
                case WHITE_QUEEN, BLACK_QUEEN -> resolveQueenMoves(square);
                case WHITE_KING, BLACK_KING -> {
                    kingSquare = square;
                    yield resolveKingMoves(square);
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


    List<Move> resolvePawnMoves(int fromSquare) {
        List<Move> moves = new ArrayList<>();
        var board = position.board();

        boolean firstMove;
        int toSquare;

        if (position.whiteToMove()) {
            firstMove = 8 <= fromSquare && fromSquare <= 15;
        } else {
            firstMove = 48 <= fromSquare && fromSquare <= 55;
        }

        // One Square forward
        toSquare = fromSquare + forward;
        if (!position.isHorizontalEdge(toSquare) &&
                position.isEmpty(toSquare)) {
            moves.add(new Move(fromSquare, toSquare));
        }

        // Two squares forward on first move
        toSquare = fromSquare + 2 * forward;
        if (firstMove &&
                position.isEmpty(fromSquare + forward) &&
                position.isEmpty(toSquare)) {
            moves.add(new Move(fromSquare, toSquare));
        }

        // Take forward left if enemy piece is there
        toSquare = fromSquare + forwardLeft;
        if (!position.isLeftOrHorizontalEdge(toSquare) &&
                board[toSquare] instanceof Piece p &&
                p.colour() != position.isWhiteToMove()) {
            moves.add(new Move(fromSquare, toSquare));
        }

        // Take forward right if enemy piece is there
        toSquare = fromSquare + forwardRight;
        if (!position.isRightOrHorizontalEdge(toSquare) &&
                board[toSquare] instanceof  Piece p &&
                p.colour() != position.isWhiteToMove()) {
            moves.add(new Move(fromSquare, toSquare));
        }

        return moves;
    }


    List<Move> resolveRookMoves(int fromSquare) {
        List<Move> moves = new ArrayList<>();

        moves.addAll(slideMove(fromSquare, forward, position::isHorizontalEdge));
        moves.addAll(slideMove(fromSquare, -forward, position::isHorizontalEdge));
        moves.addAll(slideMove(fromSquare, right, position::isRightEdge));
        moves.addAll(slideMove(fromSquare, -right, position::isLeftEdge));

        return moves;
    }


    List<Move> resolveBishopMoves(int fromSquare) {
        List<Move> moves = new ArrayList<>();

        moves.addAll(slideMove(fromSquare, forwardLeft, position::isLeftOrHorizontalEdge));
        moves.addAll(slideMove(fromSquare, -forwardLeft, position::isRightOrHorizontalEdge));
        moves.addAll(slideMove(fromSquare, forwardRight, position::isRightOrHorizontalEdge));
        moves.addAll(slideMove(fromSquare, -forwardRight, position::isLeftOrHorizontalEdge));

        return moves;
    }


    List<Move> resolveQueenMoves(int fromSquare) {
        List<Move> moves = new ArrayList<>();

        // Queen moves are a combination of rook and bishop moves
        moves.addAll(resolveRookMoves(fromSquare));
        moves.addAll(resolveBishopMoves(fromSquare));

        return moves;
    }


    List<Move> resolveKnightMoves(int fromSquare) {
        return offsetMove(fromSquare, knightOffsets);
    }

    List<Move> resolveKingMoves(int fromSquare) {
        return offsetMove(fromSquare, kingOffsets);
    }


    private List<Move> slideMove(int fromSquare, int step, Predicate<Integer> edgeDetect) {
        List<Move> moves = new ArrayList<>();
        var board = position.board();

        int steps = 1;
        int toSquare = fromSquare + steps * step;
        while (!edgeDetect.test(toSquare)) {
            if (board[toSquare] instanceof Piece p) { // hit a piece
                // take enemy piece
                if (p.colour() != position.isWhiteToMove()) {
                    moves.add(new Move(fromSquare, toSquare));
                }
                break;
            }
            // empty square move
            moves.add(new Move(fromSquare, toSquare));
            toSquare = fromSquare + step * ++steps;
        }

        return moves;
    }


    private List<Move> offsetMove(int fromSquare, int[][] offsets) {
        List<Move> moves = new ArrayList<>();
        var board = position.board();

        for (var offset : offsets) {
            int newRank = position.rank(fromSquare) + offset[0];
            int newFile = position.file(fromSquare) + offset[1];

            if (newRank < 0 || newRank > 7 ||
                    newFile < 0 || newFile > 7) {
                continue;
            }

            int toSquare = newRank * 8 + newFile;

            if (!(board[toSquare] instanceof  Piece p &&
                    p.colour() == position.isWhiteToMove())) {
                moves.add(new Move(fromSquare, toSquare));
            }
        }

        return moves;
    }


    boolean isSquareAttacked(int square) {
        var board = position.board();
        int attackSquare;

        // Pawns
        attackSquare = square + forwardLeft;
        if (!position.isLeftOrHorizontalEdge(attackSquare) &&
                board[attackSquare] instanceof Piece p &&
                p.isPawn() &&
                p.colour() != position.isWhiteToMove()) {
            return true;
        }

        attackSquare = square + forwardRight;
        if (!position.isRightOrHorizontalEdge(attackSquare) &&
                board[attackSquare] instanceof  Piece p &&
                p.isPawn() &&
                p.colour() != position.isWhiteToMove()) {
            return true;
        }

        // Queens and Rooks
        if (checkSlide(square, forward, position::isHorizontalEdge, Piece.queensAndRooks) ||
                checkSlide(square, -forward, position::isHorizontalEdge, Piece.queensAndRooks) ||
                checkSlide(square, right, position::isRightEdge, Piece.queensAndRooks) ||
                checkSlide(square, -right, position::isLeftEdge, Piece.queensAndRooks)) {
            return true;
        }

        // Queens and Bishops
        if (checkSlide(square, forwardLeft, position::isLeftOrHorizontalEdge, Piece.queensAndBishops) ||
                checkSlide(square, -forwardLeft, position::isRightOrHorizontalEdge, Piece.queensAndBishops) ||
                checkSlide(square, forwardRight, position::isRightOrHorizontalEdge, Piece.queensAndBishops) ||
                checkSlide(square, -forwardRight, position::isLeftOrHorizontalEdge, Piece.queensAndBishops)) {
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
            int newRank = position.rank(square) + offset[0];
            int newFile = position.file(square) + offset[1];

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


    private boolean checkSlide(int square, int step, Predicate<Integer> edgeDetect, Set<Piece> attackPieces) {
        var board = position.board();

        int steps = 1;
        int toSquare = square + steps * step;
        while (!edgeDetect.test(toSquare)) {

            if (board[toSquare] instanceof Piece p) {
                if (attackPieces.contains(p) &&
                        p.colour() != position.isWhiteToMove()) {
                    return true;
                } else {
                    return false;
                }
            }
            // empty square move one step
            toSquare = square + step * ++steps;
        }

        return false;
    }
}