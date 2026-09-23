package Chess.resolver;

import Chess.core.Move;
import Chess.core.Piece;
import Chess.core.Position;

import java.util.ArrayList;
import java.util.List;

public class PawnMoveGenerator {

    public static List<Move> generate(int fromSquare, Position position) {

        int forward = position.isWhiteToMove() ? 8 : -8;
        int forwardLeft = position.isWhiteToMove() ? 7 : -9;
        int forwardRight = position.isWhiteToMove() ? 9: -7;

        List<Move> moves = new ArrayList<>();
        var board = position.board();

        boolean firstMove;
        boolean promotionMove;
        int toSquare;

        if (position.whiteToMove()) {
            firstMove = 8 <= fromSquare && fromSquare <= 15;
            promotionMove = 48 <= fromSquare && fromSquare <= 55;
        } else {
            firstMove = 48 <= fromSquare && fromSquare <= 55;
            promotionMove = 8 <= fromSquare && fromSquare <= 15;
        }

        // One Square forward
        toSquare = fromSquare + forward;
        if (!Edges.edgeDetect(fromSquare, toSquare) &&
                position.isEmpty(toSquare)) {
            if (promotionMove) {
                moves.addAll(promotionMoves(fromSquare, toSquare, position));
            } else {
                moves.add(new Move(fromSquare, toSquare, null));
            }
        }

        // Two squares forward on first move
        toSquare = fromSquare + 2 * forward;
        if (firstMove &&
                position.isEmpty(fromSquare + forward) &&
                position.isEmpty(toSquare)) {
            moves.add(new Move(fromSquare, toSquare, null));
        }

        // Take forward left if enemy piece is there
        toSquare = fromSquare + forwardLeft;
        if (!Edges.edgeDetect(fromSquare, toSquare) &&
                board[toSquare] instanceof Piece p &&
                p.colour() != position.isWhiteToMove()) {
            if (promotionMove) {
                moves.addAll(promotionMoves(fromSquare, toSquare, position));
            } else {
                moves.add(new Move(fromSquare, toSquare, null));
            }
        }

        // Take forward right if enemy piece is there
        toSquare = fromSquare + forwardRight;
        if (!Edges.edgeDetect(fromSquare, toSquare) &&
                board[toSquare] instanceof  Piece p &&
                p.colour() != position.isWhiteToMove()) {
            if (promotionMove) {
                moves.addAll(promotionMoves(fromSquare, toSquare, position));
            } else {
                moves.add(new Move(fromSquare, toSquare, null));
            }
        }

        return moves;
    }


    private static List<Move> promotionMoves(int fromSquare, int toSquare, Position position) {
        List<Move> moves = new ArrayList<>();
        for (var piece : Piece.promotionTargets) {
            if (piece.colour() == position.isWhiteToMove()) {
                moves.add(new Move(fromSquare, toSquare, piece));
            }
        }
        return moves;
    }
}
