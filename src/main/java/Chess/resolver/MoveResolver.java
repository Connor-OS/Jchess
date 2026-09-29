package Chess.resolver;

import Chess.core.*;

import java.util.*;

import static Chess.resolver.IsSquareAttacked.isSquareAttacked;
import static Chess.resolver.MoveDefinitions.*;

public class MoveResolver {

    private final Position position;
    int kingSquare;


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
        // Scan board, when friendly piece is found compute its moves
        var board = position.board();

        List<Move> moves = new ArrayList<>();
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

        boolean inCheck = isSquareAttacked(position, kingSquare);
        moves.addAll(castlingMoveGenerator.generate(position, inCheck));

        // Castling
        if (!inCheck && position.kingSideCastlingMove() instanceof Move kingSide) {
            for (int square=kingSide.fromSquare()+1; square<kingSide.toSquare(); square++) {
                if (board[square] != null || isSquareAttacked(position, kingSquare)) {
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


        // check positions between, is there a piece there? isSquareAttacked?
        // add to moves

        // Enpassent

        // play each move in moves and check if we're in check after
        moves = moves.stream().filter(this::tryMoveForCheck).toList();

        // if no moves are available then game is over, in either Checkmate or Stalemate
        if (moves.isEmpty()) {
            status = inCheck ? GameStatus.CHECKMATE: GameStatus.STALEMATE;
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

        boolean inCheck = isSquareAttacked(position,
                fromSquare == kingSquare ?
                toSquare :
                kingSquare);

        // reset board to before the move
        board[fromSquare] = fromPiece;
        board[toSquare] = toPiece;

        return !inCheck;
    }
}