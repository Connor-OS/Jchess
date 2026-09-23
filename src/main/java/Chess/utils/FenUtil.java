package Chess.utils;

import Chess.core.Piece;
import Chess.core.Position;

import static Chess.core.Position.*;
import static Chess.utils.Utils.uciToSquare;

public class FenUtil {

    private static final char[] FILE_CHARS = {'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h'};

    public static Position fromString(String fen) {
        // example fen:
        // board  - player  - castling rights - enpassant - half move - moves
        // rnbqkbnr/pppppppp/8/8/8/8/PPPPPPPP/RNBQKBNR w KQkq - 0 1
        String[] parts = fen.split(" ");
        if (parts.length != 6) throw new IllegalArgumentException("FEN must have 6 pieces");

        // Board
        Piece[] board = new Piece[64];
        int row = 7;   // rank: starts at 7 (rank 8)
        int col = 0;   // file: starts at 0 (file a)

        String placementField = parts[0];
        for (int i = 0; i < placementField.length(); i++) {
            char c = placementField.charAt(i);
            if (c == '/') {
                row--;
                col = 0;
            } else if (Character.isDigit(c)) {
                int emptySquares = c - '0';
                for (int j = 0; j < emptySquares && (row * 8 + col) < 64; j++) {
                    board[row * 8 + col++] = null;
                }
            } else {
                Piece piece = Piece.fromSymbol(c);
                if (piece != null) {
                    board[row * 8 + col] = piece;
                }
                col++;
            }
        }

        boolean whiteToMove = parts[1].charAt(0) == 'w';

        // Castling rights
        int castlingRights = 0;
        String castlingField = parts[2];
        for (char cr : castlingField.toCharArray()) {
            switch (cr) {
                case 'K' -> castlingRights |= CASTLING_WK;
                case 'Q' -> castlingRights |= CASTLING_WQ;
                case 'k' -> castlingRights |= CASTLING_BK;
                case 'q' -> castlingRights |= CASTLING_BQ;
            }
        }

        int enPassantSquare = NO_SQUARE;
        if (!parts[3].equals("-")) {
            enPassantSquare = uciToSquare(parts[3]);
        }

        int halfMoveNumber = parts.length > 4 ? Integer.parseInt(parts[4]) : 1;

        int moveNumber = parts.length > 5 ? Integer.parseInt(parts[5]) : 1;

        return new Position(board, whiteToMove, castlingRights, enPassantSquare, halfMoveNumber, moveNumber);
    }

    public static String toString(Position pos) {
        StringBuilder fen = new StringBuilder();

        // Piece placement field: rank 8 → rank 1
        for (int row = 7; row >= 0; row--) {
            int emptyCount = 0;
            for (int col = 0; col < 8; col++) {
                Piece piece = pos.board()[row * 8 + col];
                if (piece == null) {
                    emptyCount++;
                } else {
                    if (emptyCount > 0) {
                        fen.append(emptyCount);
                        emptyCount = 0;
                    }
                    fen.append(piece.getSymbol());
                }
            }
            if (emptyCount > 0) {
                fen.append(emptyCount);
            }
            if (row > 0) {
                fen.append('/');
            }
        }

        // Active color
        fen.append(' ');
        fen.append(pos.whiteToMove() ? 'w' : 'b');

        // Castling rights
        fen.append(' ');
        int cr = pos.castlingRights();
        if (cr == 0) {
            fen.append('-');
        } else {
            if ((cr & CASTLING_WK) != 0) fen.append('K');
            if ((cr & CASTLING_WQ) != 0) fen.append('Q');
            if ((cr & CASTLING_BK) != 0) fen.append('k');
            if ((cr & CASTLING_BQ) != 0) fen.append('q');
        }

        // En passant target square
        fen.append(' ');
        int ep = pos.enPassantSquare();
        if (ep == NO_SQUARE) {
            fen.append('-');
        } else {
            int fileIdx = ep % 8;    // 0-7, a-h
            int rankIdx = ep / 8;    // 0-7, 1-8 (FEN ranks: 1=lowest, 8=highest)
            fen.append(FILE_CHARS[fileIdx]);
            fen.append(rankIdx + 1);
        }

        // Halfmove clock (optional field)
        fen.append(" ").append(pos.halfMoveNumber());
        // Fullmove number (always present at end)
        fen.append(" ").append(pos.moveNumber());

        return fen.toString();
    }

}
