package Chess.resolver;

import Chess.PositionBuilder;
import Chess.PositionMocks;
import Chess.core.Move;
import Chess.core.Position;
import org.junit.jupiter.api.Test;

import java.util.List;

import static Chess.core.Piece.*;
import static Chess.core.Piece.BLACK_BISHOP;
import static Chess.core.Piece.BLACK_KING;
import static Chess.core.Piece.BLACK_KNIGHT;
import static Chess.core.Piece.BLACK_QUEEN;
import static Chess.core.Piece.BLACK_ROOK;
import static Chess.core.Piece.WHITE_BISHOP;
import static Chess.core.Piece.WHITE_KING;
import static Chess.core.Piece.WHITE_KNIGHT;

import static Chess.resolver.IsSquareAttacked.isSquareAttacked;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static Chess.resolver.MoveDefinitions.*;

class MoveResolverTest {

    @Test
    void testFindLegalMoves() {
        List<String> expected = List.of("a2a3", "a2a4", "b1a3", "b1c3", "b2b3", "b2b4", "c2c3", "c2c4", "d2d3", "d2d4",
                "e2e3", "e2e4", "f2f3", "f2f4", "g1f3", "g1h3", "g2g3", "g2g4", "h2h3", "h2h4");
        var testResolver = new MoveResolver(PositionMocks.initialPosition);

        List<Move> actual = testResolver.findLegalMoves().legalMoves();

        assertEquals(expected,
                actual.stream()
                        .map(Move::toUci)
                        .sorted()
                        .toList());
    }

    @Test
    void testFindLegalMovesBlack() {
        List<String> expected = List.of("a7a5", "a7a6", "b7b5", "b7b6", "b8a6", "b8c6", "c7c5", "c7c6", "d7d5", "d7d6",
                "e7e5", "e7e6", "f7f5", "f7f6", "g7g5", "g7g6", "g8f6", "g8h6", "h7h5", "h7h6");
        var testResolver = new MoveResolver(PositionMocks.e4Position);

        List<Move> actual = testResolver.findLegalMoves().legalMoves();

        assertEquals(expected,
                actual.stream()
                        .map(Move::toUci)
                        .sorted()
                        .toList());
    }

    private Position pinnedPosition() {
//          a b c d e f g h
//       1 | | |q| |K| | | |
//       2 | | | | | | | | |
//       3 | | | | |N| | | |
//       4 |B| | | | | | | |
//       5 | | | | | | | | |
//       6 | | | | | | | | |
//       7 | | | | | | | | |
//       8 | | | | |r| | | |

        return PositionBuilder.empty()
                .piece(WHITE_KING, "e1")
                .piece(WHITE_KNIGHT, "e3")
                .piece(WHITE_BISHOP, "a4")
                .piece(BLACK_ROOK, "e8")
                .piece(BLACK_QUEEN, "c1")
                .build();
    }

    @Test
    void testFindLegalMovesPinned() {
        List<String> expected = List.of("a4d1", "e1e2", "e1f2");
        var testResolver = new MoveResolver(pinnedPosition());

        List<Move> actual = testResolver.findLegalMoves().legalMoves();

        assertEquals(expected,
                actual.stream()
                        .map(Move::toUci)
                        .sorted()
                        .toList());
    }

    @Test
    void testIsSquareAttackedEmpty() {
        Position position = PositionBuilder.empty().build();
        var testResolver = new MoveResolver(position);

        for (int i=0; i<64; i++) {
            assertFalse(isSquareAttacked(position, i));
        }
    }

    private Position isSquareAttackedTestPosition() {

//          a b c d e f g h
//       1 |.|.|.|.|.|.|.|q|   0  1  2  3  4  5  6  7
//       2 |.|.| | | | |.|.|   8  9 10 11 12 13 14 15
//       3 |p|.|.| |.|P|.|.|  16 17 18 19 20 21 22 23
//       4 |.|k|.|P| | | |.|  24 25 26 27 28 29 30 31
//       5 |.|.|.|.| |n| |.|  32 33 34 35 36 37 38 39
//       6 |.| |.|.|.| |.|.|  40 41 42 43 44 45 46 47
//       7 | |p| |.|.|b|.|.|  48 49 50 51 52 53 54 55
//       8 |.|.|.|r|.|.|.|.|  56 57 58 59 60 61 62 63

        return PositionBuilder.empty()
                .piece(BLACK_PAWN, "b7", "a3")
                .piece(BLACK_ROOK, "d8")
                .piece(BLACK_BISHOP, "f7")
                .piece(BLACK_KNIGHT, "f5")
                .piece(BLACK_QUEEN, "h1")
                .piece(BLACK_KING, "b4")
                .piece(WHITE_PAWN, "d4", "f3")
                .build();
    }

    @Test
    void testIsSquareAttacked() {
        boolean[] expected = {
                //a     b       b      d     e       f      g      h
                true , true , true , true , true , true , true , false , // 1
                true , true , false, false, false, false, true , true , // 2
                true , true , true , false, true , true , true , true , // 3
                true , false, true , true , false, false, false, true , // 4
                true , true , true , true , false, false, false, true , // 5
                true , false, true , true , true , false, true , true , // 6
                false, false, false, true , true , false, true , true , // 7
                true , true , true , false, true , true , true , true   // 8
        };

        Position position = isSquareAttackedTestPosition();
        var testResolver = new MoveResolver(position);

        for (int i=0; i<63; i++) {
            assertEquals(expected[i], isSquareAttacked(position, i));
        }
    }


    private Position edgeCaseTestPosition() {
//       a b c d e f g h
//    1 | | | | | | | | |   0  1  2  3  4  5  6  7
//    2 | | |P|B| | | | |   8  9 10 11 12 13 14 15
//    3 | | |p| | | | | |  16 17 18 19 20 21 22 23
//    4 | | | | | | | | |  24 25 26 27 28 29 30 31
//    5 | | | | | | | | |  32 33 34 35 36 37 38 39
//    6 | | | | | | | | |  40 41 42 43 44 45 46 47
//    7 | |p| | | | | | |  48 49 50 51 52 53 54 55
//    8 | | |b| | | | | |  56 57 58 59 60 61 62 63

        return PositionBuilder.empty()
                .piece(BLACK_PAWN, "c3", "b7")
                .piece(WHITE_PAWN, "c2")
                .piece(WHITE_BISHOP, "d2")
                .whiteToMove(false)
                .build();
    }

    @Test
    void testResolveEdgeCaseMoves() {

        Position position = edgeCaseTestPosition();
        var testResolver = new MoveResolver(position);

        List<Move> actual = PawnMoveGenerator.generate(18, position);
        assertEquals(List.of("c3d2"),
                actual.stream()
                        .map(Move::toUci)
                        .sorted()
                        .toList());

        actual = SlideMoveGenerator.generate(58, position, bishopDirections);
        assertEquals(List.of("c8d7", "c8e6", "c8f5", "c8g4", "c8h3"),
                actual.stream()
                        .map(Move::toUci)
                        .sorted()
                        .toList());
    }
}







