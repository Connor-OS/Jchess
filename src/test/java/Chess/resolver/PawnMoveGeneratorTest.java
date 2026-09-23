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
import static Chess.core.Piece.BLACK_BISHOP;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class PawnMoveGeneratorTest {
    private Position pawnTestPosition() {
//          a b c d e f g h
//       1 | | | | | | | | |   0  1  2  3  4  5  6  7
//       2 |P| | |P| | | |P|   8  9 10 11 12 13 14 15
//       3 | | |q| |r| | |b|  16 17 18 19 20 21 22 23
//       4 | | | | | | | | |  24 25 26 27 28 29 30 31
//       5 | | | | | | | | |  32 33 34 35 36 37 38 39
//       6 | | | | | | | | |  40 41 42 43 44 45 46 47
//       7 | | | | | | |P| |  48 49 50 51 52 53 54 55
//       8 | |P| | | | | | |  56 57 58 59 60 61 62 63

        return PositionBuilder.empty()
                .piece(WHITE_PAWN, "a2", "d2", "h2", "b8", "g7")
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
                ),
                Arguments.of(
                        54,
                        List.of("g7g8b", "g7g8n", "g7g8q", "g7g8r")
                )
        );
    }

    @ParameterizedTest
    @MethodSource("pawnMoveCases")
    void testResolvePawnMoves(int fromSquare, List<String> expected) {

        Position position = pawnTestPosition();

        List<Move> actual = PawnMoveGenerator.generate(fromSquare, position);
        assertEquals(expected,
                actual.stream()
                        .map(Move::toUci)
                        .sorted()
                        .toList());
    }
}
