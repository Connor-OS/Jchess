package Chess;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.List;
import java.util.stream.Stream;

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

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

class MoveResolverTest {

    private Position initialPosition(boolean whiteToMove) {
//          a b c d e f g h
//       1 |R|N|B|Q|K|B|N|R|
//       2 |P|P|P|P|P|P|P|P|
//       3 | | | | | | | | |
//       4 | | | | | | | | |
//       5 | | | | | | | | |
//       6 | | | | | | | | |
//       7 |p|p|p|p|p|p|p|p|
//       8 |r|n|b|k|q|b|n|r|

        return PositionBuilder.empty()
                .piece(WHITE_PAWN, "a2", "b2", "c2", "d2", "e2", "f2", "g2", "h2")
                .piece(BLACK_PAWN, "a7", "b7", "c7", "d7", "e7", "f7", "g7", "h7")
                .piece(WHITE_ROOK, "a1", "h1")
                .piece(BLACK_ROOK, "a8", "h8")
                .piece(WHITE_KNIGHT, "b1", "g1")
                .piece(BLACK_KNIGHT, "b8", "g8")
                .piece(WHITE_BISHOP, "c1", "f1")
                .piece(BLACK_BISHOP, "c8", "f8")
                .piece(WHITE_QUEEN, "d1")
                .piece(BLACK_QUEEN, "e8")
                .piece(WHITE_KING, "e1")
                .piece(BLACK_KING, "d8")
                .whiteToMove(whiteToMove)
                .build();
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
    void testFindLegalMoves() {
        List<String> expected = List.of("a2a3", "a2a4", "b1a3", "b1c3", "b2b3", "b2b4", "c2c3", "c2c4", "d2d3", "d2d4",
                "e2e3", "e2e4", "f2f3", "f2f4", "g1f3", "g1h3", "g2g3", "g2g4", "h2h3", "h2h4");
        var testResolver = new MoveResolver(initialPosition(true));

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
        var testResolver = new MoveResolver(initialPosition(false));

        List<Move> actual = testResolver.findLegalMoves().legalMoves();

        assertEquals(expected,
                actual.stream()
                        .map(Move::toUci)
                        .sorted()
                        .toList());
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

    private Position pawnTestPosition() {
//          a b c d e f g h
//       1 | | | | | | | | |   0  1  2  3  4  5  6  7
//       2 |P| | |P| | | |P|   8  9 10 11 12 13 14 15
//       3 | | |q| |r| | |b|  16 17 18 19 20 21 22 23
//       4 | | | | | | | | |  24 25 26 27 28 29 30 31
//       5 | | | | | | | | |  32 33 34 35 36 37 38 39
//       6 | | | | | | | | |  40 41 42 43 44 45 46 47
//       7 | | | | | | | | |  48 49 50 51 52 53 54 55
//       8 | |P| | | | | | |  56 57 58 59 60 61 62 63

        return PositionBuilder.empty()
                .piece(WHITE_PAWN, "a2", "d2", "h2", "b8")
                .piece(BLACK_QUEEN, "c3")
                .piece(BLACK_ROOK, "e3")
                .piece(BLACK_BISHOP, "h3")
                .build();
    }

    static Stream<Arguments> pawnMoveCases() {
        return Stream.of(
                Arguments.of(
                        8,
                        List.of("a2a3", "a2a4")
                ),
                Arguments.of(
                        11,
                        List.of("d2c3", "d2d3", "d2d4", "d2e3")
                ),
                Arguments.of(
                        15,
                        List.of()
                ),
                Arguments.of(
                        57,
                        List.of()
                )
        );
    }

    @ParameterizedTest
    @MethodSource("pawnMoveCases")
    void testResolvePawnMoves(int fromSquare, List<String> expected) {

        Position position = pawnTestPosition();
        var testResolver = new MoveResolver(position);

        List<Move> actual = testResolver.resolvePawnMoves(fromSquare);
        assertEquals(expected,
                actual.stream()
                        .map(Move::toUci)
                        .sorted()
                        .toList());
    }

    private Position rookTestPosition() {
//          a b c d e f g h
//       1 |R| | |q| | | | |   0  1  2  3  4  5  6  7
//       2 | | | | | | | | |   8  9 10 11 12 13 14 15
//       3 | | | | | | | | |  16 17 18 19 20 21 22 23
//       4 | | | | | |p| |R|  24 25 26 27 28 29 30 31
//       5 | | | |R| | | | |  32 33 34 35 36 37 38 39
//       6 | | | | | | | | |  40 41 42 43 44 45 46 47
//       7 | | | | | | | | |  48 49 50 51 52 53 54 55
//       8 | | | | | | | | |  56 57 58 59 60 61 62 63

        return PositionBuilder.empty()
                .piece(WHITE_ROOK, "a1", "d5", "h4")
                .piece(BLACK_QUEEN, "d1")
                .piece(BLACK_PAWN, "f4")
                .build();
    }

    static Stream<Arguments> rookMoveCases() {
        return Stream.of(
                Arguments.of(
                        0,
                        List.of("a1a2", "a1a3", "a1a4" , "a1a5", "a1a6" , "a1a7" , "a1a8", "a1b1", "a1c1", "a1d1")
                ),
                Arguments.of(
                        35,
                        List.of("d5a5", "d5b5", "d5c5", "d5d1", "d5d2", "d5d3", "d5d4", "d5d6", "d5d7", "d5d8", "d5e5", "d5f5", "d5g5", "d5h5")
                ),
                Arguments.of(
                        31,
                        List.of("h4f4", "h4g4", "h4h1", "h4h2", "h4h3", "h4h5", "h4h6", "h4h7", "h4h8")
                )
        );
    }

    @ParameterizedTest
    @MethodSource("rookMoveCases")
    void testResolveRookMoves(int fromSquare, List<String> expected) {

        Position position = rookTestPosition();
        var testResolver = new MoveResolver(position);

        List<Move> actual = testResolver.resolveRookMoves(fromSquare);
        assertEquals(expected,
                actual.stream()
                        .map(Move::toUci)
                        .sorted()
                        .toList());
    }

    private Position bishopTestPosition() {
//          a b c d e f g h
//       1 | | | | | | | |B|  a1 b1 c1 d1 e1 f1 g1 h1
//       2 | | | | | |p| | |  a2 b2 c2 d2 e2 f2 g2 h2
//       3 | | | | | | | | |  a3 b3 c3 d3 e3 f3 g3 h3
//       4 | | | | | | | | |  a4 b4 c4 d4 e4 f4 g4 h4
//       5 | | | |B| |q| | |  a5 b5 c5 d5 e5 f5 g5 h5
//       6 | | | | | | | | |  a6 b6 c6 d6 e6 f6 g5 h6
//       7 |P| | | | | | | |  a7 b7 c7 d7 e7 f7 g7 h7
//       8 | | |B| | | | | |  a8 b8 c8 d8 e8 f8 g8 h8

        return PositionBuilder.empty()
                .piece(WHITE_BISHOP, "h1", "d5", "c8")
                .piece(WHITE_PAWN, "a7")
                .piece(BLACK_PAWN, "f2")
                .piece(BLACK_QUEEN, "f5")
                .build();
    }

    static Stream<Arguments> bishopMoveCases() {
        return Stream.of(
                Arguments.of(
                        35,
                        List.of("d5a2", "d5a8", "d5b3", "d5b7", "d5c4", "d5c6", "d5e4", "d5e6", "d5f3", "d5f7", "d5g2", "d5g8"
                        )
                ),
                Arguments.of(
                        7,
                        List.of( "h1e4", "h1f3", "h1g2")
                ),
                Arguments.of(
                        58,
                        List.of( "c8a6", "c8b7", "c8d7", "c8e6", "c8f5"
                        )
                )
        );
    }

    @ParameterizedTest
    @MethodSource("bishopMoveCases")
    void testResolveBishopMoves(int fromSquare, List<String> expected) {

        Position position = bishopTestPosition();
        var testResolver = new MoveResolver(position);

        List<Move> actual = testResolver.resolveBishopMoves(fromSquare);

        assertEquals(expected,
                actual.stream()
                        .map(Move::toUci)
                        .sorted()
                        .toList());
    }

    private Position knightTestPosition() {

//          a b c d e f g h
//       1 | | | | | | | | |
//       2 | | |P| | | | | |
//       3 | |p| |p| | | | |
//       4 | | | |N| | | | |
//       5 | |p| | | |p| | |
//       6 | | |P| |P| | | |
//       7 |N| | | | | | | |
//       8 | | | | | | | |N|

        return PositionBuilder.empty()
                .piece(WHITE_KNIGHT, "d4", "a7", "h8")
                .piece(WHITE_PAWN, "c2", "c6", "e6")
                .piece(BLACK_PAWN, "b3", "d3", "b5", "f5")
                .build();
    }

    static Stream<Arguments> knightMoveCases() {
        return Stream.of(
                Arguments.of(
                        27,
                        List.of(
                                "d4b3",
                                "d4b5",
                                "d4e2",
                                "d4f3",
                                "d4f5"
                        )
                ),
                Arguments.of(
                        48,
                        List.of(
                                "a7b5",
                                "a7c8"
                        )
                ),
                Arguments.of(
                        63,
                        List.of(
                                "h8f7",
                                "h8g6"
                        )
                )
        );
    }

    @ParameterizedTest
    @MethodSource("knightMoveCases")
    void testResolveKnightMoves(int fromSquare, List<String> expected) {

        Position position = knightTestPosition();
        var testResolver = new MoveResolver(position);

        List<Move> actual = testResolver.resolveKnightMoves(fromSquare);

        assertEquals(expected,
                actual.stream()
                        .map(Move::toUci)
                        .sorted()
                        .toList());
    }

    private Position queenTestPosition() {

//          a b c d e f g h
//       1 | | | | | | | | |
//       2 | | | | | | | | |
//       3 | | |p| | | | | |
//       4 | | | | | | | | |
//       5 | | | |Q|P|q| | |
//       6 | | | | | | | | |
//       7 | |p| | | | |P| |
//       8 | | | | | | | |Q|

        return PositionBuilder.empty()
                .piece(WHITE_QUEEN, "d5", "h8")
                .piece(WHITE_PAWN, "e5", "g7")
                .piece(BLACK_PAWN, "c3", "b7")
                .piece(BLACK_QUEEN, "f5")
                .build();
    }

    static Stream<Arguments> queenMoveCases() {
        return Stream.of(
                Arguments.of(
                        35,
                        List.of(
                                "d5a2",
                                "d5a5",
                                "d5b3",
                                "d5b5",
                                "d5b7",
                                "d5c4",
                                "d5c5",
                                "d5c6",
                                "d5d1",
                                "d5d2",
                                "d5d3",
                                "d5d4",
                                "d5d6",
                                "d5d7",
                                "d5d8",
                                "d5e4",
                                "d5e6",
                                "d5f3",
                                "d5f7",
                                "d5g2",
                                "d5g8",
                                "d5h1"
                        )
                ),
                Arguments.of(
                        63,
                        List.of(
                                "h8a8",
                                "h8b8",
                                "h8c8",
                                "h8d8",
                                "h8e8",
                                "h8f8",
                                "h8g8",
                                "h8h1",
                                "h8h2",
                                "h8h3",
                                "h8h4",
                                "h8h5",
                                "h8h6",
                                "h8h7"
                        )
                )
        );
    }

    @ParameterizedTest
    @MethodSource("queenMoveCases")
    void testResolveQueenMoves(int fromSquare, List<String> expected) {

        Position position = queenTestPosition();
        var testResolver = new MoveResolver(position);

        List<Move> actual = testResolver.resolveQueenMoves(fromSquare);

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
            assertFalse(testResolver.isSquareAttacked(i));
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
            assertEquals(expected[i], testResolver.isSquareAttacked(i));
        }
    }

    private Position kingTestPosition() {

//          a b c d e f g h
//       1 | | |K| | | | | |
//       2 |r| | | |Q| |p| |
//       3 | | | | | |K| | |
//       4 | | | | | | | | |
//       5 | | | | | |p| | |
//       6 | | | | | | | | |
//       7 | | | | | | | | |
//       8 | |r| |r| | | | |

        return PositionBuilder.empty()
                .piece(WHITE_KING, "b1", "f3")
                .piece(BLACK_ROOK, "a2", "b8", "d8")
                .piece(BLACK_PAWN, "f5", "g2")
                .piece(WHITE_QUEEN, "e2")
                .build();
    }

    static Stream<Arguments> kingMoveCases() {
        return Stream.of(
                Arguments.of(
                        2,
                        List.of("c1b2", "c1c2", "c1d1", "c1d2")
                ),
                Arguments.of(
                        21,
                        List.of(
                                "f3e3",
                                "f3e4",
                                "f3f2",
                                "f3f4",
                                "f3g2",
                                "f3g3",
                                "f3g4"
                        )
                )
        );
    }

    @ParameterizedTest
    @MethodSource("kingMoveCases")
    void testResolveKingMoves(int fromSquare, List<String> expected) {

        Position position = kingTestPosition();
        var testResolver = new MoveResolver(position);

        List<Move> actual = testResolver.resolveKingMoves(fromSquare);

        assertEquals(expected,
                actual.stream()
                        .map(Move::toUci)
                        .sorted()
                        .toList());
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

        List<Move> actual = testResolver.resolvePawnMoves(18);
        assertEquals(List.of("c3d2"),
                actual.stream()
                        .map(Move::toUci)
                        .sorted()
                        .toList());

        actual = testResolver.resolveBishopMoves(58);
        assertEquals(List.of("c8d7", "c8e6", "c8f5", "c8g4", "c8h3"),
                actual.stream()
                        .map(Move::toUci)
                        .sorted()
                        .toList());
    }

}







