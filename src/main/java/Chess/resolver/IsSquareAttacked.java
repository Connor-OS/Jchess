package Chess.resolver;

import Chess.core.Piece;
import Chess.core.Position;

import static Chess.resolver.MoveDefinitions.*;

import java.util.Set;


public class IsSquareAttacked {
    public static boolean isSquareAttacked(Position position, int square) {
        var board = position.board();
        int attackSquare;

        // flip forwards direction towards the attacking side for black but retain right/left directions
        if (!position.whiteToMove()) {
            forward *= -1;
            forwardLeft = -9;
            forwardRight = -7;
        }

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
        if (checkSlide(position, square, forward, Piece.queensAndRooks) ||
                checkSlide(position,  square, -forward, Piece.queensAndRooks) ||
                checkSlide(position, square, right, Piece.queensAndRooks) ||
                checkSlide(position, square, -right, Piece.queensAndRooks)) {
            return true;
        }

        // Queens and Bishops
        if (checkSlide(position, square, forwardLeft, Piece.queensAndBishops) ||
                checkSlide(position, square, -forwardLeft, Piece.queensAndBishops) ||
                checkSlide(position, square, forwardRight, Piece.queensAndBishops) ||
                checkSlide(position, square, -forwardRight, Piece.queensAndBishops)) {
            return true;
        }

        // Knights
        if (checkOffsets(position, square, knightOffsets, Piece.knights)) {
            return true;
        }

        // King
        return checkOffsets(position, square, kingOffsets, Piece.kings);
    }


    private static boolean checkOffsets(Position position, int square, int[][] offsets, Set<Piece> attackPieces) {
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


    private static boolean checkSlide(Position position, int square, int step, Set<Piece> attackPieces) {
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
