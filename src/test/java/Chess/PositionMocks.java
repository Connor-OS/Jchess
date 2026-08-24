package Chess;

import static Chess.Piece.*;
import static Chess.Piece.BLACK_BISHOP;
import static Chess.Piece.BLACK_KING;
import static Chess.Piece.BLACK_KNIGHT;
import static Chess.Piece.BLACK_QUEEN;
import static Chess.Piece.BLACK_ROOK;
import static Chess.Piece.WHITE_BISHOP;
import static Chess.Piece.WHITE_KING;
import static Chess.Piece.WHITE_KNIGHT;
import static Chess.Piece.WHITE_QUEEN;

public class PositionMocks {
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
                    .whiteToMove(false)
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
                    .whiteToMove(false)
                    .build();
}
