package Chess.utils;

import Chess.core.Position;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static Chess.PositionMocks.*;
import static Chess.PositionUtils.assertEqualPositions;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class FenUtilsTest {

    static Stream<Arguments> fenCases() {
        return Stream.of(
            Arguments.of(
                    "rnbqkbnr/pppppppp/8/8/8/8/PPPPPPPP/RNBQKBNR w KQkq - 0 1",
                    initialPosition
            ),
            Arguments.of(
                    "rnbqkbnr/pppppppp/8/8/4P3/8/PPPP1PPP/RNBQKBNR b KQkq e3 0 2",
                    e4Position
            ),
            Arguments.of(
                    "r1bqkb1r/pppp1ppp/2n2n2/4p3/2B1P3/5N2/PPPP1PPP/RNBQK2R w KQkq - 0 7",
                    openingPosition
            ),
            Arguments.of(
                    "4k2r/8/8/8/8/8/8/R3K3 w Qk - 0 1",
                    castlingWhiteQueenBlcakKingPosition
            ),

            Arguments.of(
                    "8/8/8/8/8/8/8/8 w - - 0 1",
                    emptyPostion
            )
        );
    }

    @ParameterizedTest
    @MethodSource("fenCases")
    void testFromString(String fen, Position expected) {
        Position actual = FenUtil.fromString(fen);
        assertEqualPositions(expected, actual);
    }


    @ParameterizedTest
    @MethodSource("fenCases")
    void testToString(String expected, Position position) {
        String actual = FenUtil.toString(position);
        assertEquals(expected, actual);
    }
}
