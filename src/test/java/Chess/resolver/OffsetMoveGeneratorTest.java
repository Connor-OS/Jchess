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
import static org.junit.jupiter.api.Assertions.assertEquals;

public class OffsetMoveGeneratorTest {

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

        List<Move> actual = OffsetMoveGenerator.generate(fromSquare, position, knightOffsets);

        assertEquals(expected,
                actual.stream()
                        .map(Move::toUci)
                        .sorted()
                        .toList());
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

        List<Move> actual = OffsetMoveGenerator.generate(fromSquare, position, kingOffsets);

        assertEquals(expected,
                actual.stream()
                        .map(Move::toUci)
                        .sorted()
                        .toList());
    }
}
