package Chess.resolver;

import Chess.PositionBuilder;
import Chess.core.Move;
import Chess.core.Position;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.List;
import java.util.stream.Stream;

import static Chess.core.Piece.*;
import static Chess.core.Piece.BLACK_PAWN;
import static Chess.core.Piece.BLACK_QUEEN;
import static Chess.core.Piece.WHITE_BISHOP;
import static Chess.core.Piece.WHITE_PAWN;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class SlideMoveGeneratorTest {

    int[] rookDirections = {8, -8, 1, -1};
    int[] bishopDirections = {7, -7, 9, -9};
    int[] queenDirections = {8, -8, 1, -1,
            7, -7, 9, -9};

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

        List<Move> actual = SlideMoveGenerator.generate(fromSquare, position, rookDirections);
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

        List<Move> actual = SlideMoveGenerator.generate(fromSquare, position, bishopDirections);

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

        List<Move> actual = SlideMoveGenerator.generate(fromSquare, position, queenDirections);

        assertEquals(expected,
                actual.stream()
                        .map(Move::toUci)
                        .sorted()
                        .toList());
    }

}
