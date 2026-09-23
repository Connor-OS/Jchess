package Chess;

import Chess.core.Position;

import static Chess.core.Piece.*;
import static Chess.core.Piece.BLACK_BISHOP;
import static Chess.core.Piece.BLACK_KING;
import static Chess.core.Piece.BLACK_KNIGHT;
import static Chess.core.Piece.BLACK_QUEEN;
import static Chess.core.Piece.BLACK_ROOK;
import static Chess.core.Piece.WHITE_BISHOP;
import static Chess.core.Piece.WHITE_KING;
import static Chess.core.Piece.WHITE_KNIGHT;
import static Chess.core.Piece.WHITE_QUEEN;

public class PositionMocks {
    public static Position emptyPostion =
//      "8/8/8/8/8/8/8/8 w - - 0 1"

            PositionBuilder.empty()
                    .castlingRights(0)
                    .build();

    public static Position initialPosition =
//          a b c d e f g h
//       1 |R|N|B|Q|K|B|N|R|
//       2 |P|P|P|P|P|P|P|P|
//       3 | | | | | | | | |
//       4 | | | | | | | | |
//       5 | | | | | | | | |
//       6 | | | | | | | | |
//       7 |p|p|p|p|p|p|p|p|
//       8 |r|n|b|q|k|b|n|r|
//      "rnbqkbnr/pppppppp/8/8/8/8/PPPPPPPP/RNBQKBNR w KQkq - 0 1"

            PositionBuilder.empty()
                    .piece(WHITE_PAWN, "a2", "b2", "c2", "d2", "e2", "f2", "g2", "h2")
                    .piece(BLACK_PAWN, "a7", "b7", "c7", "d7", "e7", "f7", "g7", "h7")
                    .piece(WHITE_ROOK, "a1", "h1")
                    .piece(BLACK_ROOK, "a8", "h8")
                    .piece(WHITE_KNIGHT, "b1", "g1")
                    .piece(BLACK_KNIGHT, "b8", "g8")
                    .piece(WHITE_BISHOP, "c1", "f1")
                    .piece(BLACK_BISHOP, "c8", "f8")
                    .piece(WHITE_QUEEN, "d1")
                    .piece(BLACK_QUEEN, "d8")
                    .piece(WHITE_KING, "e1")
                    .piece(BLACK_KING, "e8")
                    .build();

    public static Position e4Position =
//          a b c d e f g h
//       1 |R|N|B|K|K|B|N|R|
//       2 |P|P|P|P| |P|P|P|
//       3 | | | | | | | | |
//       4 | | | | |P| | | |
//       5 | | | | | | | | |
//       6 | | | | | | | | |
//       7 |p|p|p|p|p|p|p|p|
//       8 |r|n|b|q|k|b|n|r|
//      "rnbqkbnr/pppppppp/8/8/4P3/8/PPPP1PPP/RNBQKBNR b KQkq e3 0 2"

            PositionBuilder.empty()
                    .piece(WHITE_PAWN, "a2", "b2", "c2", "d2", "e4", "f2", "g2", "h2")
                    .piece(BLACK_PAWN, "a7", "b7", "c7", "d7", "e7", "f7", "g7", "h7")
                    .piece(WHITE_ROOK, "a1", "h1")
                    .piece(BLACK_ROOK, "a8", "h8")
                    .piece(WHITE_KNIGHT, "b1", "g1")
                    .piece(BLACK_KNIGHT, "b8", "g8")
                    .piece(WHITE_BISHOP, "c1", "f1")
                    .piece(BLACK_BISHOP, "c8", "f8")
                    .piece(WHITE_QUEEN, "d1")
                    .piece(BLACK_QUEEN, "d8")
                    .piece(WHITE_KING, "e1")
                    .piece(BLACK_KING, "e8")
                    .whiteToMove(false)
                    .moveNumber(2)
                    .enPassantSquare(20)
                    .build();

    public static Position openingPosition =
//          a b c d e f g h
//       1 |R|N|B|K|K| | |R|
//       2 |P|P|P|P| |P|P|P|
//       3 | | | | | |N| | |
//       4 | | |B| |P| | | |
//       5 | | | | |p| | | |
//       6 | | |n| | |n| | |
//       7 |p|p|p|p| |p|p|p|
//       8 |r| |b|q|k|b| |r|
//      "r1bqkb1r/pppp1ppp/2n2n2/4p3/2B1P3/5N2/PPPP1PPP/RNBQK2R w KQkq - 0 7"

            PositionBuilder.empty()
                    .piece(WHITE_PAWN, "a2", "b2", "c2", "d2", "e4", "f2", "g2", "h2")
                    .piece(BLACK_PAWN, "a7", "b7", "c7", "d7", "e5", "f7", "g7", "h7")
                    .piece(WHITE_ROOK, "a1", "h1")
                    .piece(BLACK_ROOK, "a8", "h8")
                    .piece(WHITE_KNIGHT, "b1", "f3")
                    .piece(BLACK_KNIGHT, "c6", "f6")
                    .piece(WHITE_BISHOP, "c1", "c4")
                    .piece(BLACK_BISHOP, "c8", "f8")
                    .piece(WHITE_QUEEN, "d1")
                    .piece(BLACK_QUEEN, "d8")
                    .piece(WHITE_KING, "e1")
                    .piece(BLACK_KING, "e8")
                    .whiteToMove(true)
                    .moveNumber(7)
                    .build();

    public static Position castlingWhiteQueenBlcakKingPosition =
//          a b c d e f g h
//       1 |R| | | |K| | | |
//       2 | | | | | | | | |
//       3 | | | | | | | | |
//       4 | | | | | | | | |
//       5 | | | | | | | | |
//       6 | | | | | | | | |
//       7 | | | | | | | | |
//       8 | | | | |k| | |r|
//      "4k2r/8/8/8/8/8/8/R3K3 w Qk - 0 1"

            PositionBuilder.empty()
                    .piece(WHITE_ROOK, "a1")
                    .piece(BLACK_ROOK, "h8")
                    .piece(WHITE_KING, "e1")
                    .piece(BLACK_KING, "e8")
                    .castlingRights(0b0110)
                    .build();

}
