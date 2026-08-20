package Chess;

public class Utils {

    static String squareToUci(int square) {
        return ((char) ( 97 + square % 8)) + String.valueOf(square / 8 + 1);
    }

    static int uciToSquare(String uci) {
        return (Integer.parseInt(uci.substring(1)) - 1) * 8 + (uci.charAt(0) - 97);
    }

    static String moveToUci(int fromSquare, int toSquare) {
        return squareToUci(fromSquare) + squareToUci(toSquare);
    }
}