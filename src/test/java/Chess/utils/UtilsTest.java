package Chess.utils;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static Chess.utils.Utils.*;

import static Chess.utils.Utils.squareToUci;
import static org.junit.jupiter.api.Assertions.assertEquals;

class UtilsTest {

    @ParameterizedTest
    @CsvSource({
            "0, a1",
            "1, b1",
            "63, h8",
            "7, h1",
            "8, a2",
            "56, a8",
    })
    void testSquareToUci(int square, String expected) throws Exception {
        String actual = squareToUci(square);
        assertEquals(expected, actual);
    }

    @ParameterizedTest
    @CsvSource({
            "a1, 0",
            "b1, 1",
            "h8, 63",
            "h1, 7",
            "a2, 8",
            "a8, 56"
    })
    void testUciToSquare(String uci, int expected) throws Exception {
        Integer actual = uciToSquare(uci);
        assertEquals(expected, actual);
    }

    @Test
    void testuciToSquare_roundtrip() throws Exception {
        for (int i = 0; i < 64; i++) {
            String uci = squareToUci(i);
            Integer actual = uciToSquare(uci);
            assertEquals(i, actual, "Roundtrip failed for square " + i);
       }
    }

    @ParameterizedTest
    @CsvSource({
            "0, 1, a1b1",
            "56, 63, a8h8",
            "4, 52, e1e7"
    })
    void testMoveToUci(int fromSquare, int toSquare, String expected) throws Exception {
        String actual = moveToUci(fromSquare, toSquare);
        assertEquals(expected, actual);
    }

    @Test
    void moveToUci_sameSquare() throws Exception {
        String actual = moveToUci(4, 4);
        assertEquals("e1e1", actual);
    }
}
